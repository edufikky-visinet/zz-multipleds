package com.dhasatra.multipleds.repository.prod.web;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.web.Menu;

@Repository
public interface MenuRepositoryProd extends JpaRepository<Menu, String>
{
	
}