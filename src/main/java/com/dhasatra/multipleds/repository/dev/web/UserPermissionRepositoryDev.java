package com.dhasatra.multipleds.repository.dev.web;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.web.UserPermission;
import com.dhasatra.multipleds.entity.web.UserPermissionId;

@Repository
public interface UserPermissionRepositoryDev extends JpaRepository<UserPermission, UserPermissionId>
{
	
}