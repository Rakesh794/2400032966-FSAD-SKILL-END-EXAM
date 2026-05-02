package com.klu.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.fsad.exam.model.Delivery;
import com.klu.fsad.exam.service.DeliveryService;

@RestController
@RequestMapping("/delivery")
public class DeliveryController 
{
    @Autowired
    private DeliveryService deliveryService;

    // POST → Add Delivery
    @PostMapping("/add")
    public Delivery addDelivery(@RequestBody Delivery delivery) 
    {
        return deliveryService.addDelivery(delivery);
    }

    // DELETE → Delete Delivery
    @DeleteMapping("/delete/{id}")
    public String deleteDelivery(@PathVariable int id) 
    {
        return deliveryService.deleteDelivery(id);
    }
}
