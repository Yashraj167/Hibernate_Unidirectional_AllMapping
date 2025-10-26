package com.jsp.mobileprocessors.entity;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

@Entity
public class Mobile {

	@Id
	int imei;
	String Brand;
	String model;
	double price;
	int cameraPx;
	@OneToOne
	Processor pr;
	
	public Mobile() {
		// TODO Auto-generated constructor stub
	}

	public Mobile(int imei, String brand, String model, double price, int cameraPx, Processor pr) {
		super();
		this.imei = imei;
		Brand = brand;
		this.model = model;
		this.price = price;
		this.cameraPx = cameraPx;
		this.pr = pr;
	}

	public int getImei() {
		return imei;
	}

	public void setImei(int imei) {
		this.imei = imei;
	}

	public String getBrand() {
		return Brand;
	}

	public void setBrand(String brand) {
		Brand = brand;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getCameraPx() {
		return cameraPx;
	}

	public void setCameraPx(int cameraPx) {
		this.cameraPx = cameraPx;
	}

	public Processor getPr() {
		return pr;
	}

	public void setPr(Processor pr) {
		this.pr = pr;
	}
	
	
	
}
