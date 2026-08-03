package com.ty.hibernate;

import java.util.List;

import javax.persistence.Cacheable;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;

@Entity
@Cacheable
public class Account {
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE,generator="acc_seq")
	@SequenceGenerator(name="acc_seq",initialValue = 12345676,allocationSize = 6,sequenceName = "account_Sequence")
	private long account_id;
	private String acc_type;
	private double balance;
	@ManyToMany(mappedBy = "cust_accounts")
	private List<Customer> customers;
	@ManyToOne
	@JoinColumn(name="branch_id")
	private Branch branch_account;
	public long getAccount_id() {
		return account_id;
	}
	public void setAccount_id(long account_id) {
		this.account_id = account_id;
	}
	public String getAcc_type() {
		return acc_type;
	}
	public void setAcc_type(String acc_type) {
		this.acc_type = acc_type;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public List<Customer> getCustomers() {
		return customers;
	}
	public void setCustomers(List<Customer> customers) {
		this.customers = customers;
	}
	public Branch getBranch_account() {
		return branch_account;
	}
	public void setBranch_account(Branch branch_account) {
		this.branch_account = branch_account;
	}
	
	
	

}
