package com.dhasatra.multipleds.repository.prod.cl;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.cl.IpWhiteList;
import com.dhasatra.multipleds.entity.cl.IpWhiteListId;

@Repository
public interface IpWhiteListRepositoryProd extends JpaRepository<IpWhiteList, IpWhiteListId>
{
	
}