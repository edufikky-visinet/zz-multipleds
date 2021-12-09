package com.dhasatra.multipleds.repository.prod.ft;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.ft.TransDetailMidtrans;

@Repository
public interface TransDetailMidtransRepositoryProd extends JpaRepository<TransDetailMidtrans, Long>
{
	List<TransDetailMidtrans> findByTransIdGreaterThan(Long transId, Pageable pageable);
	
}