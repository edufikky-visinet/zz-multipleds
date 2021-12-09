package com.dhasatra.multipleds.repository.dev;

import java.util.Date;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.PublicHoliday;

@Repository
public interface PublicHolidayRepositoryDev extends JpaRepository<PublicHoliday, Date>
{
	
}