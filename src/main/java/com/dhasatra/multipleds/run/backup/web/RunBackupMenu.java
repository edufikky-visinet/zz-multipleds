package com.dhasatra.multipleds.run.backup.web;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import com.dhasatra.multipleds.entity.web.Menu;
import com.dhasatra.multipleds.repository.dev.web.MenuRepositoryDev;
import com.dhasatra.multipleds.repository.prod.web.MenuRepositoryProd;

import lombok.extern.log4j.Log4j2;

@Log4j2
//@Component
public class RunBackupMenu implements CommandLineRunner
{
	@Autowired
	private MenuRepositoryProd repoProd;
	
	@Autowired
	private MenuRepositoryDev repoDev;
	
	@Override
	public void run(String... args) throws Exception 
	{
		Date startRun = new Date();
		
		log.info("\n\nRun {}\n", this.getClass().getName());
				
		Sort sort = Sort.by(Sort.Direction.ASC, "name");
		
		Date startRead = new Date();
		
		// Read records from prod server
		List<Menu> list = repoProd.findAll(sort);
		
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
		}
		
		Date endWrite = new Date();
		
		log.info("\ndone, time diff (read: {}, write: {})\n", endRead.getTime() - startRead.getTime(), endWrite.getTime() - startWrite.getTime());
		
		log.info("\n\nAll done, runtime: {}\n", new Date().getTime() - startRun.getTime());
	}

}