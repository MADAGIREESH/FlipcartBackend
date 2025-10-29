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
@Table(name="product")
@NoArgsConstructor
@Setter
@Getter
@AllArgsConstructor
public class HomeProducts {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	
	@Column(name="id")
	private int id;
	
	@Column(name="name")
	private String name;
	
	@Column(name="description", length = 5000)
	private String description;
	
	@Column(name="price")
	private double price;
	
	@Column(name="stock")
	private String stock;
	
	@Column(name="categoryid")
	private int categoryid;
	
	@Column(name="merchantid")
	private int merchantid;
	
	@Column(name="brand")
	private String brand;
	
	@Column(name="image", length = 10000)
	private String image;
	
	@CreationTimestamp // Automatically set timestamp
    @Column(name="createdat", updatable = false)
	private Timestamp createdat;

}
