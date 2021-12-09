package com.dhasatra.multipleds.repository.prod.ft;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.ft.CityRegencyBss;

@Repository
public interface CityRegencyBssRepositoryProd extends JpaRepository<CityRegencyBss, String>
{
	
}