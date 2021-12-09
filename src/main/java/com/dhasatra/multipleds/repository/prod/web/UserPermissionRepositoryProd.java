package com.dhasatra.multipleds.repository.prod.web;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.web.UserPermission;
import com.dhasatra.multipleds.entity.web.UserPermissionId;

@Repository
public interface UserPermissionRepositoryProd extends JpaRepository<UserPermission, UserPermissionId>
{
	
}