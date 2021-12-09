package com.dhasatra.multipleds.repository.prod;

import java.util.Date;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.PublicHoliday;

@Repository
public interface PublicHolidayRepositoryProd extends JpaRepository<PublicHoliday, Date>
{
	
}