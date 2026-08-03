package com.ty.hibernate;

import java.util.List;

import javax.persistence.Cacheable;
import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;

@Entity
@Cacheable
public class Branch {
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE,generator="branch_seq")
	@SequenceGenerator(name="branch_seq",initialValue = 106,allocationSize = 1,sequenceName = "branch_Sequence")
	private int branch_id;
	private String name;
	private String address;
	@ManyToOne
	@JoinColumn(name="bank_id")
	private Bank bank;
	@OneToMany(mappedBy="branch_loan",cascade = CascadeType.ALL)
	private List<Loan> loans;
	@OneToMany(mappedBy="branch_account",cascade = CascadeType.ALL)
	private List<Account> account;
	public int getBranch_id() {
		return branch_id;
	}
	public void setBranch_id(int branch_id) {
		this.branch_id = branch_id;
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
	public Bank getBank() {
		return bank;
	}
	public void setBank(Bank bank) {
		this.bank = bank;
	}
	public List<Loan> getLoans() {
		return loans;
	}
	public void setLoans(List<Loan> loans) {
		this.loans = loans;
	}
	public List<Account> getAccount() {
		return account;
	}
	public void setAccount(List<Account> account) {
		this.account = account;
	}

}
