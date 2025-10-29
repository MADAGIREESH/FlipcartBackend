package com.springboot.entity;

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
@Table(name="oderitem")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Orderitem {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name="id")
	private int id;
	
	@Column(name="orderid")
	private int orderid;
	
	@Column(name="productid")
	private int productid;
	
	@Column(name="quantity")
	private int quantity;
	
	@Column(name="price")
	private double price;

}
