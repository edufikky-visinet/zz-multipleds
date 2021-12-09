package com.dhasatra.multipleds.repository.prod.ft;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.ft.PartnerCallbackMidtrans;

@Repository
public interface PartnerCallbackMidtransRepositoryProd extends JpaRepository<PartnerCallbackMidtrans, Long>
{
	List<PartnerCallbackMidtrans> findByIdGreaterThan(Long id, Pageable pageable);
	
}