package com.dhasatra.multipleds.repository.dev.va;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.va.PartnerCallbackBni;

@Repository
public interface PartnerCallbackBniRepositoryDev extends JpaRepository<PartnerCallbackBni, Long>
{
	
}