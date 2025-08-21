package com.example.service;

import com.example.model.ShipmentType;
import com.example.repo.ShipmentTypeRepository;
import org.springframework.stereotype.Service;

@Service
public interface IShipmentTypeService {
   public Integer saveShipmentType(ShipmentType st);
}
