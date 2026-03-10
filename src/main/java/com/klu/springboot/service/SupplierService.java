package com.klu.springboot.service;

import java.util.List;

import com.klu.springboot.entity.Supplier;

public interface SupplierService 
{
    public String addSupplier(Supplier supplier);
    public String updateSupplier(Supplier supplier);
    public String deleteSupplier(int sid);
    public List<Supplier> displaySuppliers();
    public Supplier displaySupplierById(int sid);
    public long displaySupplierCount();
}