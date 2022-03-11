package com.dhasatra.multipleds.repository.prod.va;

import java.util.Date;
import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.va.VaColumnMerchantOnly;

@Repository
public interface VaColumnMerchantOnlyRepositoryProd extends JpaRepository<VaColumnMerchantOnly, String>
{
	List<VaColumnMerchantOnly> findByCreatedDateTimeBetweenAndMerchantIdIsNotNull(Date startDateTime, Date endDateTime, Pageable pageable);
	
}