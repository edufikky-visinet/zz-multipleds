package com.dhasatra.multipleds.run.backup;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import com.dhasatra.multipleds.entity.Email;
import com.dhasatra.multipleds.repository.dev.EmailRepositoryDev;
import com.dhasatra.multipleds.repository.prod.EmailRepositoryProd;

import lombok.extern.log4j.Log4j2;

@Log4j2
//@Component
public class RunBackupEmail implements CommandLineRunner
{
	@Autowired
	private EmailRepositoryProd repoProd;
	
	@Autowired
	private EmailRepositoryDev repoDev;
	
	@Override
	public void run(String... args) throws Exception 
	{
		log.info("\n\nRun {}\n", this.getClass().getName());
		
		Date dateLess = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").parse("2021-09-01 00:00:00.000");
		
		int limit = 1000;
		int totalPages = 6;
				
		long idGreater = 39839l;
		
		Long lastId = null;
		for(int i=0; i<totalPages; i++)
		{
			Pageable page = PageRequest.of(i, limit, Sort.by("id"));
			Date startRead = new Date();
			
			// Read records from prod server
			List<Email> list = repoProd.findByCreatedDateTimeLessThanAndIdGreaterThan(dateLess, idGreater, page);
			
			Date endRead = new Date();
			
//			for(Email rec:list)
//			{
//				//log.info("\nId: {} | CreatedDateTime: {}\n", rec.getId(), rec.getCreatedDateTime());
//				
//				lastId = rec.getId();
//			}
			lastId = list.get(list.size() - 1).getId();
			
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
		
		log.info("\n\nAll done, last id: {}\n", lastId);
	}

}