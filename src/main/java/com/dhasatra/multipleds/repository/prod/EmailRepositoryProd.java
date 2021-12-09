package com.dhasatra.multipleds.repository.prod;

import java.util.Date;
import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.Email;

@Repository
public interface EmailRepositoryProd extends JpaRepository<Email, Long>
{
	List<Email> findByCreatedDateTimeLessThanAndIdGreaterThan(Date createdDateTime, Long id, Pageable pageable);
	
}