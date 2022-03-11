package com.dhasatra.multipleds.run.backup.va;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import com.dhasatra.multipleds.entity.va.VaColumnMerchantOnly;
import com.dhasatra.multipleds.repository.dev.va.VaColumnMerchantOnlyRepositoryDev;
import com.dhasatra.multipleds.repository.prod.va.VaColumnMerchantOnlyRepositoryProd;

import lombok.extern.log4j.Log4j2;

@Log4j2
//@Component
public class RunBackupVaColumnMerchantOnly implements CommandLineRunner
{
	@Autowired
	private VaColumnMerchantOnlyRepositoryProd repoProd;
	
	@Autowired
	private VaColumnMerchantOnlyRepositoryDev repoDev;
	
	@Override
	public void run(String... args) throws Exception 
	{
		Date startRun = new Date();
		
		log.info("\n\nRun {}\n", this.getClass().getName());
		
		Date startDateTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").parse("2021-07-01 00:00:00.000");
		Date endDateTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").parse("2021-08-31 23:59:59.999");
		
		int limit = 50000;
		int totalPages = 32;
						
		for(int i=0; i<totalPages; i++)
		{
			Pageable page = PageRequest.of(i, limit, Sort.by("createdDateTime"));
			Date startRead = new Date();
			
			// Read records from prod server
			List<VaColumnMerchantOnly> list = repoProd.findByCreatedDateTimeBetweenAndMerchantIdIsNotNull(startDateTime, endDateTime, page);
			
			Date endRead = new Date();
						
			Date startWrite = new Date();
			
			// Store records to dev server
			try
			{
				repoDev.saveAll(list);
			}
			catch(Exception ex)
			{
				log.catching(ex);
				log.info("\npage {} error, break from loop", i);
				break;
			}
			
			Date endWrite = new Date();
			
			log.info("\npage {} done, time diff (read: {}, write: {})\n", i, endRead.getTime() - startRead.getTime(), endWrite.getTime() - startWrite.getTime());
		}
		
		log.info("\n\nAll done, runtime: {}\n", new Date().getTime() - startRun.getTime());
	}

}