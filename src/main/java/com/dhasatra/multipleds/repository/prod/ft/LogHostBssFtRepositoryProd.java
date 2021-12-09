package com.dhasatra.multipleds.repository.prod.ft;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.ft.LogHostBssFt;

@Repository
public interface LogHostBssFtRepositoryProd extends JpaRepository<LogHostBssFt, Long>
{
	List<LogHostBssFt> findByIdGreaterThan(Long id, Pageable pageable);
	
}