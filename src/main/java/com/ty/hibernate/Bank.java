package com.ty.hibernate;

import java.util.List;

import javax.persistence.Cacheable;
import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;

@Entity
@Cacheable
public class Bank {
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE,generator="bank_seq")
	@SequenceGenerator(name="bank_seq",initialValue = 10,allocationSize = 5,sequenceName = "bank_Sequence")
	private int code;
	private String name;
	private String address;
	@OneToMany(mappedBy = "bank",cascade = CascadeType.ALL)
	private List<Branch> branch;
	public int getCode() {
		return code;
	}
	public void setCode(int code) {
		this.code = code;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public List<Branch> getBranch() {
		return branch;
	}
	public void setBranch(List<Branch> branch) {
		this.branch = branch;
	}
}
