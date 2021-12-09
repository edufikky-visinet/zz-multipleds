package com.dhasatra.multipleds.repository.prod.va;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.va.LogHostBri;

@Repository
public interface LogHostBriRepositoryProd extends JpaRepository<LogHostBri, Long>
{
	List<LogHostBri> findByIdGreaterThan(Long id, Pageable pageable);
	
}