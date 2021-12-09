package com.dhasatra.multipleds.repository.dev.web;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.web.Permission;

@Repository
public interface PermissionRepositoryDev extends JpaRepository<Permission, String>
{
	
}