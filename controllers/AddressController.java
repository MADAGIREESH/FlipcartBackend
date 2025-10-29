package com.springboot.controllers;

import com.springboot.entity.Addresses;
import com.springboot.service.AddressesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/flipcart/addresses")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class AddressController {
    
    @Autowired
    private AddressesService addressesService;
    
    @GetMapping("/user/{userid}")
    public List<Addresses> getAddressesByUserId(@PathVariable int userid) {
        return addressesService.getAddressesByUserId(userid);
    }
    
    @GetMapping("/{id}")
    public Addresses getAddressById(@PathVariable int id) {
        return addressesService.getAddressById(id);
    }
    
    @PostMapping
    public String addAddress(@RequestBody Addresses address) {
        return addressesService.addAddress(address);
    }
    
    @PutMapping("/{id}")
    public String updateAddress(@PathVariable int id, @RequestBody Addresses address) {
        return addressesService.updateAddress(id, address);
    }
    
    @DeleteMapping("/{id}")
    public String deleteAddress(@PathVariable int id) {
        return addressesService.deleteAddress(id);
    }
}
