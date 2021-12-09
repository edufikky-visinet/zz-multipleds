package com.dhasatra.multipleds.repository.prod.ft;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.ft.TransDetailBss;

@Repository
public interface TransDetailBssRepositoryProd extends JpaRepository<TransDetailBss, Long>
{
	List<TransDetailBss> findByTransIdGreaterThan(Long transId, Pageable pageable);
	
}