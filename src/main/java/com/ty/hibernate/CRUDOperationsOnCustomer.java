package com.ty.hibernate;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class CRUDOperationsOnCustomer {
	public static Scanner sc=new Scanner(System.in);
	public static EntityManager receiveEntityManager() {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("sharmi");
		EntityManager em=emf.createEntityManager();
		return em;		
	}
	public static void insertCustomer() {
		EntityManager em=receiveEntityManager();
		EntityTransaction et=em.getTransaction();
		
		
		Customer cust=new Customer();
//		System.out.println("Enter customer id : ");
//		cust.setCust_id(sc.nextInt());
		System.out.println("Enter customer name : ");
		cust.setName(sc.next());
		System.out.println("Enter customer address : ");
		cust.setAddress(sc.next());
		System.out.println("Enter customer Phone number : ");
		cust.setPhone(sc.nextLong());
		List<Account> accounts=new ArrayList<Account>();
		System.out.println("How many accounts you want to link");
		int n=sc.nextInt();
		for(int i=0;i<n;i++) {
			System.out.println("enter Account id :");
			Account account =em.find(Account.class,sc.nextLong());
			if(account!=null) {
				accounts.add(account);
				System.out.println("Account was linked successfully....");
			}
			else
				System.out.println("Record is not presented on this account id.");
		}
		cust.setCust_accounts(accounts);
		List<Loan> loans=new ArrayList<Loan>();
		System.out.println("How many loans you want to link");
		int num=sc.nextInt();
		for(int i=0;i<num;i++) {
			System.out.println("enter loan id :");
			Loan loan =em.find(Loan.class,sc.nextInt());
			if(loan!=null) {
				loans.add(loan);
				System.out.println("Loan was Linked Successfully....");
			}
			else
				System.out.println("Record is not presented on this loan id.");
		}
		cust.setCust_loans(loans);
		
		et.begin();
		em.persist(cust);
		et.commit();
		System.out.println("Customer data successfully inserted.....");
		
		
	}
	public static void updateCustomer() {
		EntityManager em=receiveEntityManager();
		EntityTransaction et=em.getTransaction();
		System.out.println("Enter which id You want to update.....");
		Customer customer=em.find(Customer.class,sc.nextInt());
		if(customer!=null) {
			System.out.println("Which one you want to Update name or address or phone number");
			System.out.println("1.To update name.");
			System.out.println("2.To Update address");
			System.out.println("3.To Update phonenumber");
			int n=sc.nextInt();
			switch(n) {
			case 1:
				System.out.println("Enter name to update");
				customer.setName(sc.next());
				break;
			case 2:
				System.out.println("Enter address to update");
				customer.setAddress(sc.next());
				break;
			case 3:
				System.out.println("Enter phonenumber to update");
				customer.setPhone(sc.nextLong());
				break;
			default:
				System.out.println("Enter valid Choice");
				
			}
			et.begin();
			em.merge(customer);
			et.commit();
			System.out.println("data Updated SuccessFully......");
		}
		else
			System.out.println("No record found on this id......");
	}
	public static void deleteCustomer() {
		EntityManager em=receiveEntityManager();
		EntityTransaction et=em.getTransaction();
		System.out.println("Enter which id You want to delete.....");
		Customer customer=em.find(Customer.class,sc.nextInt());
		if(customer!=null) {
			et.begin();
			em.remove(customer);
			et.commit();
			System.out.println("Customer Deleted successfully");
		}
		else
			System.out.println("No record found on this id......");
	}
	public static void fetchAllCustomerRecord() {
		EntityManager em=receiveEntityManager();
		Query query=em.createQuery("select c from Customer c");
		List<Customer> customers=query.getResultList();
		if(customers!=null) {
			for(Customer customer:customers) {
				System.out.println("---------- Customers -----------");
				System.out.println("customer Id : "+customer.getCust_id());
				System.out.println("Customer name : "+customer.getName());
				System.out.println("customer address : "+customer.getAddress());
				System.out.println("Customer Phone Number : "+customer.getPhone());
				List<Account> accounts=customer.getCust_accounts();
				for(Account account:accounts) {
					System.out.println("----------------- Account --------------");
					System.out.println(" account id : "+account.getAccount_id());
					System.out.println("Account type : "+account.getAcc_type());
					System.out.println("Account balance : "+account.getBalance());
				}
				List<Loan> loans=customer.getCust_loans();
				for(Loan loan:loans) {
					System.out.println("---------- Loan -------------");
					System.out.println("Loan id : "+loan.getLoanId());
					System.out.println("loan Type : "+loan.getLoan_type());
					System.out.println("loan amount : "+loan.getLoan_amount());
					System.out.println("--------------------------------------------");
				}
			}
		}
		else
			System.out.println("No record found in the table.....");
	}

}
