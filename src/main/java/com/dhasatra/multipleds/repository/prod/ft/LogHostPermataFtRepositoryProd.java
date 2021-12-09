package com.dhasatra.multipleds.repository.prod.ft;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.ft.LogHostPermataFt;

@Repository
public interface LogHostPermataFtRepositoryProd extends JpaRepository<LogHostPermataFt, Long>
{
	List<LogHostPermataFt> findByIdGreaterThan(Long id, Pageable pageable);
	
}