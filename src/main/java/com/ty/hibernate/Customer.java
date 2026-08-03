package com.ty.hibernate;

import java.util.List;

import javax.persistence.Cacheable;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.SequenceGenerator;

@Entity
@Cacheable
public class Customer {
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE,generator="customer_seq")
	@SequenceGenerator(name="customer_seq",initialValue = 602,allocationSize = 5,sequenceName = "customer_Sequence")
	private int cust_id;
	private String name;
	private long phone;
	private String address;
	@ManyToMany
	@JoinTable(joinColumns = @JoinColumn(name="customer_id"),inverseJoinColumns = @JoinColumn(name="account_id"))
	private List<Account> cust_accounts;
	@ManyToMany
	@JoinTable(joinColumns = @JoinColumn(name="customer_id"),inverseJoinColumns = @JoinColumn(name="loan_id"))
	private List<Loan> cust_loans;
	public int getCust_id() {
		return cust_id;
	}
	public void setCust_id(int cust_id) {
		this.cust_id = cust_id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public long getPhone() {
		return phone;
	}
	public void setPhone(long phone) {
		this.phone = phone;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public List<Account> getCust_accounts() {
		return cust_accounts;
	}
	public void setCust_accounts(List<Account> cust_accounts) {
		this.cust_accounts = cust_accounts;
	}
	public List<Loan> getCust_loans() {
		return cust_loans;
	}
	public void setCust_loans(List<Loan> cust_loans) {
		this.cust_loans = cust_loans;
	}
}
