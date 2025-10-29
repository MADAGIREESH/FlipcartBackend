package com.springboot.service;

import java.util.List;
import jakarta.servlet.http.HttpSession;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.entity.Users;
import com.springboot.repositories.UserRepository;

@Service
public class UserService {
	
	@Autowired
	private UserRepository flipcartRepo;

	public List<Users> getAllUsers() {
		
		List<Users> list = flipcartRepo.findAll();
		return list;
	}
	public Users getByUsers(int id) {
		Users user = flipcartRepo.findById(id);
		
		return user;
	}

	public String insertUser(Users user) {
		
		Users save = flipcartRepo.save(user);
		if(save!=null) {
			return save.getUsername()+"you are details are saved successfully";
		}
		return "your details are not saved";
	}

	public String updateUser(int id, Users user) {
		
		if(flipcartRepo.findById(id)==null) {
			flipcartRepo.save(user);
			String name = user.getUsername();
			return name+" your details are updated successfully";
		}
		else {
			
			return "your details are not there in the database";
		}
	}

	public String deleteUser(int id) {
		
		if(flipcartRepo.findById(id)!=null) {
			flipcartRepo.deleteById(id);
			return "your are successfully deleted";
		}
		else {
			
			return "your details are not found";
		}
	}
	public Optional<Users> loginUser(String email, String password, HttpSession session) {
		Optional<Users> loginuser = flipcartRepo.findByEmailAndPassword(email, password);
		Users users = loginuser.get();
		
		session.setAttribute("userId",users.getUserid());
		
        return loginuser;
    }

	

}
