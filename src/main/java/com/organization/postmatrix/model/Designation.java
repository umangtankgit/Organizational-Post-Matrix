package com.organization.postmatrix.model;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
@Entity
@Table(name="designations")
public class Designation {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long des_id;
	
	private String des_name;
	
	@ManyToOne
	@JoinColumn(name="office_id")
	private Office office;

	public long getDes_id() {
		return des_id;
	}

	public void setDes_id(long des_id) {
		this.des_id = des_id;
	}

	public String getDes_name() {
		return des_name;
	}

	public void setDes_name(String des_name) {
		this.des_name = des_name;
	}

	public Office getOffice() {
		return office;
	}

	public void setOffice(Office office) {
		this.office = office;
	}
	
	
}
