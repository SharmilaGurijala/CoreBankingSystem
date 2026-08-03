package com.ty.hibernate;

import java.util.List;

import javax.persistence.Cacheable;
import javax.persistence.CascadeType;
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
public class Loan {
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE,generator="loan_seq")
	@SequenceGenerator(name="loan_seq",initialValue = 1003,allocationSize = 1,sequenceName = "loan_Sequence")
	private int loanId;
	private String loan_type;
	private double loan_amount;
	@ManyToMany(mappedBy="cust_loans",cascade = CascadeType.ALL)
	private List<Customer> customer;
	@ManyToOne
	@JoinColumn(name="branch_id")
	private Branch branch_loan;
	public int getLoanId() {
		return loanId;
	}
	public void setLoanId(int loanId) {
		this.loanId = loanId;
	}
	public String getLoan_type() {
		return loan_type;
	}
	public void setLoan_type(String loan_type) {
		this.loan_type = loan_type;
	}
	public double getLoan_amount() {
		return loan_amount;
	}
	public void setLoan_amount(double loan_amount) {
		this.loan_amount = loan_amount;
	}
	public List<Customer> getCustomer() {
		return customer;
	}
	public void setCustomer(List<Customer> customer) {
		this.customer = customer;
	}
	public Branch getBranch_loan() {
		return branch_loan;
	}
	public void setBranch_loan(Branch branch_loan) {
		this.branch_loan = branch_loan;
	}
	
	
}
