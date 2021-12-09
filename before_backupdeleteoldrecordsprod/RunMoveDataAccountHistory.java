package com.dhasatra.multipleds;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import com.dhasatra.multipleds.entity.AccountHistory;
import com.dhasatra.multipleds.repository.local.AccountHistoryRepositoryLocal;
import com.dhasatra.multipleds.repository.prod.AccountHistoryRepositoryProd;

import lombok.extern.log4j.Log4j2;

@Log4j2
//@Component
public class RunMoveDataAccountHistory implements CommandLineRunner
{
	@Autowired
	private AccountHistoryRepositoryProd accountHistoryRepositoryProd;
	
	@Autowired
	private AccountHistoryRepositoryLocal accountHistoryRepositoryLocal;
	
	@Override
	public void run(String... args) throws Exception 
	{
//		//log.info("\nRun count prod: {}, count local: {}\n", accountHistoryRepositoryProd.count(), accountHistoryRepositoryLocal.count());
//		
//		long targetId = 11601050;
//		int totalPages = 220;
//		int limit = 10000;
//		
//		Long lastId = 0l;
//		for(int i=0; i<totalPages; i++)
//		{
//			Pageable page = PageRequest.of(i, limit, Sort.by("id"));
//			Date startRead = new Date();
//			List<AccountHistory> listProd = accountHistoryRepositoryProd.findByIdGreaterThan(targetId, page);
//			Date endRead = new Date();
//			List<AccountHistory> listLocal = new ArrayList<>();
//			for(AccountHistory ahProd:listProd)
//			{
//				//log.info("\nId: {}", ahProd.getId());
//				lastId = ahProd.getId();
//				
//				AccountHistory ahLocal = new AccountHistory();
//				ahLocal.setAccountNumber(ahProd.getAccountNumber());
//				ahLocal.setCreatedBy(ahProd.getCreatedBy());
//				ahLocal.setCreatedDateTime(ahProd.getCreatedDateTime());
//				ahLocal.setDescription(ahProd.getDescription());
//				ahLocal.setReference(ahProd.getReference());
//				ahLocal.setPosition(ahProd.getPosition());
//				ahLocal.setAmount(ahProd.getAmount());
//				ahLocal.setBalance(ahProd.getBalance());
//				ahLocal.setDebit(ahProd.getDebit());
//				ahLocal.setCredit(ahProd.getCredit());
//				
//				// Add new Account History to List Local
//				listLocal.add(ahLocal);
//			}
//			
//			Date startWrite = new Date();
//			// Store List Local to local database
//			try
//			{
//				accountHistoryRepositoryLocal.saveAll(listLocal);
//			}
//			catch(Exception ex)
//			{
//				log.catching(ex);
//				log.info("\npage {} error, break from loop", i);
//				break;
//			}
//			Date endWrite = new Date();
//			
//			// Calculate time diff read
//			long diffInMilliesRead = Math.abs(endRead.getTime() - startRead.getTime());
//		    long diffRead = TimeUnit.MILLISECONDS.convert(diffInMilliesRead, TimeUnit.MILLISECONDS);
//		    
//		    // Calculate time diff read
//		    long diffInMilliesWrite = Math.abs(endWrite.getTime() - startWrite.getTime());
//		    long diffWrite = TimeUnit.MILLISECONDS.convert(diffInMilliesWrite, TimeUnit.MILLISECONDS);
//			
//			log.info("\npage {} done, time diff - read {} - write {}", i, diffRead, diffWrite);
//		}
//		
//		log.info("\nAll done, last id: {}", lastId);
		
	}

}