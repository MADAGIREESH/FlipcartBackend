package com.springboot.entity;

import java.sql.Timestamp;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="merchant")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Merchant {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name="id")
	private int id;
	@Column(name="username")
	private String username;
	
	@Column(name="email")
	private String email;
	
	@Column(name="password")
	private String password;
	
	@Column(name="companyname")
	private String companyname;
	
	@Column(name="pannumber")
	private String pannumber;
	
	@Column(name="gstnumber")
	private String gstnumber;
	
	@Column(name="mobile")
	private String mobile;
	
	@Column(name="addressline")
	private String addressline;
	
	@Column(name="city")
	private String city;
	
	@Column(name="state")
	private String state;
	
	@Column(name="postalcode")
	private String postalcode;
	
	@Column(name="role")
	private String role;
	
	@CreationTimestamp	
	@Column(name="createdat")
	private Timestamp createdat;
	
	
	
	
	

}
