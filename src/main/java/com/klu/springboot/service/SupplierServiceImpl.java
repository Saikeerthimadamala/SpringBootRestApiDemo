package com.klu.springboot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.springboot.entity.Supplier;
import com.klu.springboot.repository.SupplierRepository;

@Service
public class SupplierServiceImpl implements SupplierService
{
    
    @Autowired
    private SupplierRepository repository;

    @Override
    public String addSupplier(Supplier supplier) 
    {
        repository.save(supplier);
        return "Supplier Added Successfully";
    }

    @Override
    public String updateSupplier(Supplier supplier)
    {
        Optional<Supplier> optionalsupplier = repository.findById(supplier.getId());
        
        if(optionalsupplier.isPresent())
        {
            Supplier s = optionalsupplier.get();
            
            s.setName(supplier.getName());
            s.setContactEmail(supplier.getContactEmail());
            s.setVerified(supplier.isVerified());
            
            repository.save(s);
            
            return "Supplier Updated Successfully";
        }
        else
        {
            return "Supplier Id Not Found to Update";
        }
    }

    @Override
    public String deleteSupplier(int sid) 
    {
        Optional<Supplier> optionalsupplier = repository.findById(sid);
        
        if(optionalsupplier.isPresent())
        {
            Supplier s = optionalsupplier.get();
            repository.delete(s);
            
            return "Supplier Deleted Successfully";
        }
        else
        {
            return "Supplier Id Not Found to Delete";
        }
    }

    @Override
    public List<Supplier> displaySuppliers() 
    {
        return repository.findAll();
    }

    @Override
    public Supplier displaySupplierById(int sid)
    {
        return repository.findById(sid).orElse(null);
    }

    @Override
    public long displaySupplierCount() 
    {
        return repository.count();
    }
}