package com.dhasatra.multipleds.repository.dev.cl;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.cl.Account;

@Repository
public interface AccountRepositoryDev extends JpaRepository<Account, String>
{
	
}