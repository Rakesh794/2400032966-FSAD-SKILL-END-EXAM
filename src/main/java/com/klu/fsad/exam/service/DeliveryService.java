package com.klu.fsad.exam.service;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klu.fsad.exam.model.Delivery;
import com.klu.fsad.exam.repository.DeliveryRepository;

@Service
public class DeliveryService 
{
    @Autowired
    private DeliveryRepository deliveryRepository;

    // Add Delivery
    public Delivery addDelivery(Delivery delivery) 
    {
        if(delivery.getDeliveryId() == 0)
        {
            throw new RuntimeException("Delivery ID must not be null or zero");
        }
        return deliveryRepository.save(delivery);
    }

    // Delete Delivery
    public String deleteDelivery(int id) 
    {
        Optional<Delivery> delivery = deliveryRepository.findById(id);

        if(delivery.isPresent()) 
        {
            deliveryRepository.deleteById(id);
            return "Delivery Deleted Successfully";
        } 
        else 
        {
            return "Delivery Not Found";
        }
    }
}
