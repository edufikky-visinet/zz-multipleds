package com.dhasatra.multipleds.repository.prod.va;

import java.util.Date;
import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.va.Va;

@Repository
public interface VaRepositoryProd extends JpaRepository<Va, String>
{
	List<Va> findByCreatedDateTimeBetween(Date startDateTime, Date endDateTime, Pageable pageable);
	
}