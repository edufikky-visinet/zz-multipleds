package com.dhasatra.multipleds.repository.local;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.AccountHistory;

@Repository
public interface AccountHistoryRepositoryLocal extends JpaRepository<AccountHistory, Long>
{
	
}