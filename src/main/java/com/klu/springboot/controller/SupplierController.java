package com.klu.springboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klu.springboot.entity.Supplier;
import com.klu.springboot.service.SupplierService;

@RestController
@RequestMapping("supplierapi")
public class SupplierController 
{
    @Autowired
    private SupplierService service;
   
    @GetMapping("/")
    public String home()
    {
        return "Spring Boot Rest API - Supplier JPA Demo";
    }
    
    @PostMapping("/add")
    public ResponseEntity<String> addSupplier(@RequestBody Supplier s) 
    {
        String output = service.addSupplier(s);
        return ResponseEntity.status(201).body(output);
    }
    
    @PutMapping("/update")
    public ResponseEntity<String> updateSupplier(@RequestBody Supplier s)
    {
        String output = service.updateSupplier(s);
        return ResponseEntity.status(200).body(output);
    }
    
    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteSupplier(@RequestParam int id)
    {
        String output = service.deleteSupplier(id);
        return ResponseEntity.status(200).body(output);
    }
    
    @GetMapping("/displayall")
    public ResponseEntity<List<Supplier>> displaySuppliers()
    {
        List<Supplier> supplierlist = service.displaySuppliers();
        return ResponseEntity.ok().body(supplierlist);
    }
    
    @GetMapping("/display/{id}")
    public ResponseEntity<String> displaySupplierById(@PathVariable int id)
    {
        Supplier s = service.displaySupplierById(id);
        
        if(s != null)
        {
            return ResponseEntity.ok().body(s.toString());
        }
        else
        {
            return ResponseEntity.ok().body("Supplier ID Not Found");
        }
    }
    
    @GetMapping("/suppliercount")
    public ResponseEntity<String> displaySupplierCount()
    {
        long count = service.displaySupplierCount();
        return ResponseEntity.status(200).body("Total Suppliers = " + count);
    }
}