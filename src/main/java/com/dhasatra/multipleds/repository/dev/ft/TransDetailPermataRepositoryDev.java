package com.dhasatra.multipleds.repository.dev.ft;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.ft.TransDetailPermata;

@Repository
public interface TransDetailPermataRepositoryDev extends JpaRepository<TransDetailPermata, Long>
{
	
}