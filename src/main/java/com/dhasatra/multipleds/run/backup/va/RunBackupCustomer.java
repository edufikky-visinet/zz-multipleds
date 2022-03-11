package com.dhasatra.multipleds.run.backup.va;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import com.dhasatra.multipleds.entity.va.Customer;
import com.dhasatra.multipleds.repository.dev.va.CustomerRepositoryDev;
import com.dhasatra.multipleds.repository.prod.va.CustomerRepositoryProd;

import lombok.extern.log4j.Log4j2;

@Log4j2
//@Component
public class RunBackupCustomer implements CommandLineRunner
{
	@Autowired
	private CustomerRepositoryProd repoProd;
	
	@Autowired
	private CustomerRepositoryDev repoDev;
	
	@Override
	public void run(String... args) throws Exception 
	{
		Date startRun = new Date();
		
		log.info("\n\nRun {}\n", this.getClass().getName());
		
		long idGreater = 10149242l;
		
		int limit = 25000;
		int totalPages = 2;		
				
		Long lastId = null;
		for(int i=0; i<totalPages; i++)
		{
			Pageable page = PageRequest.of(i, limit, Sort.by("id"));
			Date startRead = new Date();
			
			// Read records from prod server
			List<Customer> list = repoProd.findByIdGreaterThan(idGreater, page);
			
			Date endRead = new Date();
			
//			for(Customer rec:list)
//			{
//				//log.info("\nId: {}\n", rec.getId());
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
				
		log.info("\n\nAll done, last id: {}, runtime: {}\n", lastId, new Date().getTime() - startRun.getTime());
	}

}