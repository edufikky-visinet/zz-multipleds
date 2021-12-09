package com.dhasatra.multipleds.repository.prod.va;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.va.ChannelCode;
import com.dhasatra.multipleds.entity.va.ChannelCodeId;

@Repository
public interface ChannelCodeRepositoryProd extends JpaRepository<ChannelCode, ChannelCodeId>
{
	
}