package com.dhasatra.multipleds.repository.dev;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.Partner;

@Repository
public interface PartnerRepositoryDev extends JpaRepository<Partner, String>
{
	
}