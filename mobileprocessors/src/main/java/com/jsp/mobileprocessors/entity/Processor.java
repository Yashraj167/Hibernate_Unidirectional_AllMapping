package com.jsp.mobileprocessors.entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Processor {

	@Id
	int id;
	String name;
	double clockSpeed;
	int core;
	boolean integratedGPU;
	
	public Processor() {
		// TODO Auto-generated constructor stub
	}

	public Processor(int id, String name, double clockSpeed, int core, boolean integratedGPU) {
		super();
		this.id = id;
		this.name = name;
		this.clockSpeed = clockSpeed;
		this.core = core;
		this.integratedGPU = integratedGPU;
	}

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

	public double getClockSpeed() {
		return clockSpeed;
	}

	public void setClockSpeed(double clockSpeed) {
		this.clockSpeed = clockSpeed;
	}

	public int getCore() {
		return core;
	}

	public void setCore(int core) {
		this.core = core;
	}

	public boolean isIntegratedGPU() {
		return integratedGPU;
	}

	public void setIntegratedGPU(boolean integratedGPU) {
		this.integratedGPU = integratedGPU;
	}
	
	
}
