package com.dhasatra.multipleds.repository.dev.cl;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.cl.IpWhiteList;
import com.dhasatra.multipleds.entity.cl.IpWhiteListId;

@Repository
public interface IpWhiteListRepositoryDev extends JpaRepository<IpWhiteList, IpWhiteListId>
{
	
}