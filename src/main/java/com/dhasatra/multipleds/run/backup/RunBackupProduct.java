package com.dhasatra.multipleds.run.backup;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import com.dhasatra.multipleds.entity.Product;
import com.dhasatra.multipleds.repository.dev.ProductRepositoryDev;
import com.dhasatra.multipleds.repository.prod.ProductRepositoryProd;

import lombok.extern.log4j.Log4j2;

@Log4j2
//@Component
public class RunBackupProduct implements CommandLineRunner
{
	@Autowired
	private ProductRepositoryProd repoProd;
	
	@Autowired
	private ProductRepositoryDev repoDev;
	
	@Override
	public void run(String... args) throws Exception 
	{
		log.info("\n\nRun {}\n", this.getClass().getName());
		
		int totalPages = 1;
		int limit = 10;
		
		String lastName = null;
		for(int i=0; i<totalPages; i++)
		{
			Pageable page = PageRequest.of(i, limit, Sort.by("name"));
			Date startRead = new Date();
			
			// Read records from prod server
			List<Product> list = repoProd.findAll(page).getContent();
			
			Date endRead = new Date();
			
			for(Product rec:list)
			{
				log.info("\nName: {}\n", rec.getName());
				
				lastName = rec.getName();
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
		
		log.info("\n\nAll done, last name: {}\n", lastName);
	}

}