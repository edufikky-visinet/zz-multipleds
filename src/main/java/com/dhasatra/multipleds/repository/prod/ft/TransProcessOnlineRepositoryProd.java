package com.dhasatra.multipleds.repository.prod.ft;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.ft.TransProcessOnline;

@Repository
public interface TransProcessOnlineRepositoryProd extends JpaRepository<TransProcessOnline, Long>
{
	List<TransProcessOnline> findByTransIdGreaterThan(Long transId, Pageable pageable);
	
}