package com.dhasatra.multipleds.repository.prod.va;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.va.Merchant;
import com.dhasatra.multipleds.entity.va.MerchantId;

@Repository
public interface MerchantRepositoryProd extends JpaRepository<Merchant, MerchantId>
{
	
}