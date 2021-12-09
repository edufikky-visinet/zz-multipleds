package com.dhasatra.multipleds.repository.prod.cl;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.cl.RemitChargeAmount;

@Repository
public interface RemitChargeAmountRepositoryProd extends JpaRepository<RemitChargeAmount, Long>
{
	
}