package com.springboot.entity;

import java.sql.Timestamp;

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
@Table(name="waitinglist")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor

public class WaitingList {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	
	@Column(name="id")
	private int id;
	
	@Column(name="userid")
	private int userid;
	
	@Column(name="productid")
	private int productid;
	
	@Column(name="requestat")
	private Timestamp requestat;
	
	@Column(name="notified")
	private boolean notified;

}
