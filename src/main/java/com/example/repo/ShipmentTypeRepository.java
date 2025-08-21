package com.example.repo;

import com.example.model.ShipmentType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface ShipmentTypeRepository extends JpaRepository<ShipmentType, Integer> {

}
