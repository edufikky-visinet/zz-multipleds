package com.dhasatra.multipleds.repository.prod.va;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.va.PartnerSettlementHistory;

@Repository
public interface PartnerSettlementHistoryRepositoryProd extends JpaRepository<PartnerSettlementHistory, Long>
{
	List<PartnerSettlementHistory> findByIdGreaterThan(Long id, Pageable pageable);
	
}