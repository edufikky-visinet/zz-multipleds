package com.dhasatra.multipleds.run.backup.cl;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import com.dhasatra.multipleds.entity.cl.Client;
import com.dhasatra.multipleds.repository.dev.cl.ClientRepositoryDev;
import com.dhasatra.multipleds.repository.prod.cl.ClientRepositoryProd;

import lombok.extern.log4j.Log4j2;

@Log4j2
//@Component
public class RunBackupClient implements CommandLineRunner
{
	@Autowired
	private ClientRepositoryProd repoProd;
	
	@Autowired
	private ClientRepositoryDev repoDev;
	
	@Override
	public void run(String... args) throws Exception 
	{
		log.info("\n\nRun {}\n", this.getClass().getName());
		
		int totalPages = 1;
		int limit = 20;
		
		String lastId = null;
		for(int i=0; i<totalPages; i++)
		{
			Pageable page = PageRequest.of(i, limit, Sort.by("id"));
			Date startRead = new Date();
			
			// Read records from prod server
			List<Client> list = repoProd.findAll(page).getContent();
			
			Date endRead = new Date();
			
			for(Client rec:list)
			{
				log.info("\nId: {}\n", rec.getId());
				
				lastId = rec.getId();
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
		
		log.info("\n\nAll done, last id: {}\n", lastId);
	}

}