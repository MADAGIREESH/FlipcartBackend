package com.springboot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.entity.Merchant;
import com.springboot.repositories.MerchantRepository;

import jakarta.servlet.http.HttpSession;

@Service
public class MerchantService {
	@Autowired
	private MerchantRepository MerchantRepo;

	public List<Merchant> getAllMerchant() {

		List<Merchant> list = MerchantRepo.findAll();
		return list;
	}
	
	
	public Merchant getMerchantById(int id) {
		Merchant merchant = MerchantRepo.findById(id);
		return merchant;
	}

	public String insertMerchant(Merchant merchant) {

		Merchant save = MerchantRepo.save(merchant);
		if(save!=null) {
			return save.getUsername()+"you are details are saved successfully";
		}
		return "your details are not saved" ;
	}

	public String updateMerchant(int id, Merchant merchant) {

		if(MerchantRepo.findById(id)==null) {
			MerchantRepo.save(merchant);
			String name = merchant.getUsername();
			return name+" your details are updated successfully";
		}
		else {

			return "your details are not there in the database";
		}
	}

	public String deleteMerchant(int id) {

		if(MerchantRepo.findById(id)!=null) {
			MerchantRepo.deleteById(id);
			return "your are successfully deleted";
		}
		else {

			return "your details are not found";
		}
	}
	public Optional<Merchant> loginMerchant(String email, String password,HttpSession session) {
		Optional<Merchant> byEmailAndPassword = MerchantRepo.findByEmailAndPassword(email, password);
		Merchant merchant = byEmailAndPassword.get();
		session.setAttribute("merchantid", merchant.getId());
		return byEmailAndPassword;
	}



}
