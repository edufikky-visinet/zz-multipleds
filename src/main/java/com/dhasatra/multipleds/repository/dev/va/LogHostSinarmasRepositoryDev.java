package com.dhasatra.multipleds.repository.dev.va;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.va.LogHostSinarmas;

@Repository
public interface LogHostSinarmasRepositoryDev extends JpaRepository<LogHostSinarmas, Long>
{
	
}