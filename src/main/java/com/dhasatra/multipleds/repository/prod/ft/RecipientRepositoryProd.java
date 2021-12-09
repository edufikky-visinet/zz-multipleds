package com.dhasatra.multipleds.repository.prod.ft;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.ft.Recipient;

@Repository
public interface RecipientRepositoryProd extends JpaRepository<Recipient, Long>
{
	List<Recipient> findByIdGreaterThan(Long id, Pageable pageable);
	
}