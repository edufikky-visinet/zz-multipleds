package com.dhasatra.multipleds.repository.dev.va;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.va.ClientWithdrawal;

@Repository
public interface ClientWithdrawalRepositoryDev extends JpaRepository<ClientWithdrawal, Long>
{
	
}