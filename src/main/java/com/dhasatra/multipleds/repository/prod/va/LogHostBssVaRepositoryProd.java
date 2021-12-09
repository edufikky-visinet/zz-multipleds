package com.dhasatra.multipleds.repository.prod.va;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.va.LogHostBssVa;

@Repository
public interface LogHostBssVaRepositoryProd extends JpaRepository<LogHostBssVa, Long>
{
	List<LogHostBssVa> findByIdGreaterThan(Long id, Pageable pageable);
	
}