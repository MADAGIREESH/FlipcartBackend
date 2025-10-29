package com.springboot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.entity.Addresses;
import com.springboot.repositories.AddressRepository;

@Service
public class AddressesService {
    
    @Autowired
    private AddressRepository addressesRepository;
    
    public List<Addresses> getAddressesByUserId(int userid) {
        return addressesRepository.findByUserid(userid);
    }
    
    public Addresses getAddressById(int id) {
        return addressesRepository.findById(id).orElse(null);
    }
    
    public String addAddress(Addresses address) {
        try {
            addressesRepository.save(address);
            return "Address added successfully";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
    
    public String updateAddress(int id, Addresses address) {
        try {
            Optional<Addresses> existingAddress = addressesRepository.findById(id);
            if (existingAddress.isPresent()) {
                address.setId(id);
                addressesRepository.save(address);
                return "Address updated successfully";
            }
            return "Address not found";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
    
    public String deleteAddress(int id) {
        try {
            addressesRepository.deleteById(id);
            return "Address deleted successfully";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}
