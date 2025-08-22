package com.example.service.impl;

import com.example.model.ShipmentType;
import com.example.repo.ShipmentTypeRepository;
import com.example.service.IShipmentTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShipmentTypeServiceImpl implements IShipmentTypeService {
    @Autowired
    private ShipmentTypeRepository repo;

    @Override
    public List<ShipmentType> getAllShipmentType() {
        // call repository findAll method
        List<ShipmentType> lst=  repo.findAll();
        return lst;
    }

    @Override
    public Integer saveShipmentType(ShipmentType st) {

        ShipmentType  ist = repo.save(st);
        System.out.println(ist);
        return  ist.getId();
    }
}
