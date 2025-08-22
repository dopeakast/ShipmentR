package com.example.service;

import com.example.model.ShipmentType;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface IShipmentTypeService {
   public Integer saveShipmentType(ShipmentType st);

   List<ShipmentType> getAllShipmentType();


}
