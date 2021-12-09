package com.dhasatra.multipleds.repository.prod.ft;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.ft.TransactionFt;

@Repository
public interface TransactionFtRepositoryProd extends JpaRepository<TransactionFt, Long>
{
	List<TransactionFt> findByIdGreaterThan(Long id, Pageable pageable);
	
}