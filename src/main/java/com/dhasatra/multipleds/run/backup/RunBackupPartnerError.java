package com.dhasatra.multipleds.run.backup;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import com.dhasatra.multipleds.entity.PartnerError;
import com.dhasatra.multipleds.repository.dev.PartnerErrorRepositoryDev;
import com.dhasatra.multipleds.repository.prod.PartnerErrorRepositoryProd;

import lombok.extern.log4j.Log4j2;

@Log4j2
//@Component
public class RunBackupPartnerError implements CommandLineRunner
{
	@Autowired
	private PartnerErrorRepositoryProd repoProd;
	
	@Autowired
	private PartnerErrorRepositoryDev repoDev;
	
	@Override
	public void run(String... args) throws Exception 
	{
		log.info("\n\nRun {}\n", this.getClass().getName());
		
		int totalPages = 1;
		int limit = 100;
		
		//String lastCode = null;
		for(int i=0; i<totalPages; i++)
		{
			Pageable page = PageRequest.of(i, limit, Sort.by("id"));
			Date startRead = new Date();
			
			// Read records from prod server
			List<PartnerError> list = repoProd.findAll(page).getContent();
			
			Date endRead = new Date();
			
			for(PartnerError rec:list)
			{
				log.info("\nPartner: {} | Code: {}\n", rec.getId().getPartnerName(), rec.getId().getCode());
				
				//lastCode = rec.getCode();
			}
			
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
		
		//log.info("\n\nAll done, last code: {}\n", lastCode);
		log.info("\n\nAll done\n");
	}

}