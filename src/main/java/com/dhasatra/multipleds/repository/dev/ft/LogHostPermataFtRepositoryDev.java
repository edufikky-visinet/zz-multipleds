package com.dhasatra.multipleds.repository.dev.ft;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.ft.LogHostPermataFt;

@Repository
public interface LogHostPermataFtRepositoryDev extends JpaRepository<LogHostPermataFt, Long>
{
	
}