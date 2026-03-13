package com.klef.springboot.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="transport_table")
public class Transport 
{
	@Id
	@Column(name="transport_id")
	private int id;

	@Column(name="transport_name",nullable=false)
	private String name;

	@Column(name="transport_date",nullable=false)
	private String date;

	@Column(name="transport_status",nullable=false)
	private String status;

	@Column(name="transport_type")
	private String type;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}
}