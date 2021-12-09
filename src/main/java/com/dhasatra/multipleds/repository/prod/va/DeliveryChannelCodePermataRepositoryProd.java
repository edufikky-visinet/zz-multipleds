package com.dhasatra.multipleds.repository.prod.va;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.va.DeliveryChannelCodePermata;

@Repository
public interface DeliveryChannelCodePermataRepositoryProd extends JpaRepository<DeliveryChannelCodePermata, String>
{
	
}