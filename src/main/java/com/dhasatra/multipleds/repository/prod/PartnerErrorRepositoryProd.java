package com.dhasatra.multipleds.repository.prod;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.PartnerError;
import com.dhasatra.multipleds.entity.PartnerErrorId;

@Repository
public interface PartnerErrorRepositoryProd extends JpaRepository<PartnerError, PartnerErrorId>
{
	
}