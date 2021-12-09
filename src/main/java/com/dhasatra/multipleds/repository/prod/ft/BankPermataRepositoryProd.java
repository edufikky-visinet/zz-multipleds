package com.dhasatra.multipleds.repository.prod.ft;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.ft.BankPermata;

@Repository
public interface BankPermataRepositoryProd extends JpaRepository<BankPermata, String>
{
	
}