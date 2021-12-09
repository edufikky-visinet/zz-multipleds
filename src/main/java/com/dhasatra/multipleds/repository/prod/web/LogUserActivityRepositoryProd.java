package com.dhasatra.multipleds.repository.prod.web;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.web.LogUserActivity;

@Repository
public interface LogUserActivityRepositoryProd extends JpaRepository<LogUserActivity, Long>
{
	List<LogUserActivity> findByIdGreaterThan(Long id, Pageable pageable);
	
}