package com.dhasatra.multipleds.run.backup.ft;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import com.dhasatra.multipleds.entity.ft.TransDetailMidtrans;
import com.dhasatra.multipleds.repository.dev.ft.TransDetailMidtransRepositoryDev;
import com.dhasatra.multipleds.repository.prod.ft.TransDetailMidtransRepositoryProd;

import lombok.extern.log4j.Log4j2;

@Log4j2
//@Component
public class RunBackupTransDetailMidtrans implements CommandLineRunner
{
	@Autowired
	private TransDetailMidtransRepositoryProd repoProd;
	
	@Autowired
	private TransDetailMidtransRepositoryDev repoDev;
	
	@Override
	public void run(String... args) throws Exception 
	{
		Date startRun = new Date();
		
		log.info("\n\nRun {}\n", this.getClass().getName());
		
		long idGreater = 7192457l;
		
		int limit = 8354;
		int totalPages = 1;
		
		Long lastTransId = null;
		for(int i=0; i<totalPages; i++)
		{
			Pageable page = PageRequest.of(i, limit, Sort.by("transId"));
			Date startRead = new Date();
			
			// Read records from prod server
			List<TransDetailMidtrans> list = repoProd.findByTransIdGreaterThan(idGreater, page);
			
			Date endRead = new Date();
			
			//for(TransDetailMidtrans rec:list) lastId = rec.getId();
			lastTransId = list.get(list.size() - 1).getTransId();
						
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
		
		log.info("\n\nAll done, last transid: {}, runtime: {}\n", lastTransId, new Date().getTime() - startRun.getTime());
	}

}