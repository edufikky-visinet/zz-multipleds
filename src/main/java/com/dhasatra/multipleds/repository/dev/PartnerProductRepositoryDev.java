package com.dhasatra.multipleds.repository.dev;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.PartnerProduct;

@Repository
public interface PartnerProductRepositoryDev extends JpaRepository<PartnerProduct, String>
{
	
}