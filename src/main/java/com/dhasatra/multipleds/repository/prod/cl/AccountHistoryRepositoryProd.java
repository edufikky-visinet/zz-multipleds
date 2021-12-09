package com.dhasatra.multipleds.repository.prod.cl;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.cl.AccountHistory;

@Repository
public interface AccountHistoryRepositoryProd extends JpaRepository<AccountHistory, Long>
{
	List<AccountHistory> findByIdGreaterThan(Long id, Pageable pageable);
	
}