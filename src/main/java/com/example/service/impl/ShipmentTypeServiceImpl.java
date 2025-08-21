package com.example.service.impl;

import com.example.model.ShipmentType;
import com.example.repo.ShipmentTypeRepository;
import com.example.service.IShipmentTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ShipmentTypeServiceImpl implements IShipmentTypeService {
    @Autowired
    private ShipmentTypeRepository repo;

    @Override
    public Integer saveShipmentType(ShipmentType st) {

        ShipmentType  ist = repo.save(st);
        System.out.println(ist);
        return  ist.getId();
    }
}
