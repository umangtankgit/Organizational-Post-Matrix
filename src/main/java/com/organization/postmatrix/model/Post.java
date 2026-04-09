package com.organization.postmatrix.model;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
@Entity
@Table(name="posts")
public class Post {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long post_id;
	
	private String post_name;
	
	@ManyToOne
	@JoinColumn(name="dep_id")
	private Department department;
	
	@ManyToOne
	@JoinColumn(name="office_id")
	private Office office;

	private int no_of_positions;
	public long getPost_id() {
		return post_id;
	}

	public void setPost_id(long post_id) {
		this.post_id = post_id;
	}

	public String getPost_name() {
		return post_name;
	}

	public void setPost_name(String post_name) {
		this.post_name = post_name;
	}

	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}

	public Office getOffice() {
		return office;
	}

	public void setOffice(Office office) {
		this.office = office;
	}
	public int getNo_of_positions() {
		return no_of_positions;
	}

	public void setNo_of_positions(int no_of_positions) {
		this.no_of_positions = no_of_positions;
	}
}
