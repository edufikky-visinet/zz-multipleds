package com.dhasatra.multipleds.repository.prod;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.Product;

@Repository
public interface ProductRepositoryProd extends JpaRepository<Product, String>
{
	
}