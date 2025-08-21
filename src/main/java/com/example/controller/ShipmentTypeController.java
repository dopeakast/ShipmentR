package com.example.controller;

import com.example.model.ShipmentType;
import com.example.service.IShipmentTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


@Controller
@RequestMapping("/st")
public class ShipmentTypeController {
    @Autowired
    private IShipmentTypeService service;

    @GetMapping("/ship")
    public String ShowRegister(){
        return "ShipmentTypeRegister";
    }
    // on click submit
    @PostMapping("/save")
    public String saveShipmentType(@ModelAttribute ShipmentType shipmentType, RedirectAttributes model){
        // call service
       Integer id = service.saveShipmentType(shipmentType);
       String msg= "shipment type '"+id+", is created ";

        model.addFlashAttribute("Message", msg);
        return "redirect:/st/ship";
    }



}
