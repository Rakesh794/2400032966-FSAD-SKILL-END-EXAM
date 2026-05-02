package com.klu.fsad.exam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.fsad.exam.model.Delivery;

public interface DeliveryRepository extends JpaRepository<Delivery, Integer> 
{
}
