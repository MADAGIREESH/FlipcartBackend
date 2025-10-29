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
@Table(name="orders")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Orders {
	
	@Id
	@GeneratedValue(strategy =  GenerationType.AUTO)
	@Column(name="id")
	private int id;
	
	@Column(name="userid")
	private int userid;
	
	@Column(name="totalprice")
	private double totalprice;
	
	@Column(name="status")
	private String status;
	
	@Column(name="paymentmethod")
	private String paymentmethod;
	
	@Column(name="Shippingaddressid")
	private int Shippingaddressid; // this is the address.id
	@CreationTimestamp
	@Column(name="createdat")
	private Timestamp createdat=new Timestamp(System.currentTimeMillis());

}
