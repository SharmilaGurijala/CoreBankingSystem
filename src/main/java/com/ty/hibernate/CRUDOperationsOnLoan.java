package com.ty.hibernate;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class CRUDOperationsOnLoan {
	public static Scanner sc=new Scanner(System.in);
	public static EntityManager receiveEntityManager() {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("sharmi");
		EntityManager em=emf.createEntityManager();
		return em;		
	}
	public static void createLoan() {
		EntityManager em=receiveEntityManager();
		EntityTransaction et=em.getTransaction();
		System.out.println("enter Which branch id you need to take the loan....");
		Branch branch=em.find(Branch.class, sc.nextInt());
		if(branch!=null) {
			System.out.println("How many loans You want to take....");
			int n=sc.nextInt();
			for(int i=0;i<n;i++) {
				Loan loan=new Loan();
//				System.out.println("enter loan id : ");
//				loan.setLoanId(sc.nextInt());
				System.out.println("Enter loan type : ");
				loan.setLoan_type(sc.next());
				System.out.println("Enter amount : ");
				loan.setLoan_amount(sc.nextDouble());
				loan.setBranch_loan(branch);
				et.begin();
				em.persist(loan);
				et.commit();
				
			}
			System.out.println("Records Inserted.....");			
		}
		else
			System.out.println("***** What ever you are entering the branch id is not presented *****");
	}
	public static void updateLoan() {
		EntityManager em=receiveEntityManager();
		EntityTransaction et=em.getTransaction();
		System.out.println("enter Which loan id you need to update .....");
		Loan loan=em.find(Loan.class, sc.nextInt());
		if(loan!=null) {
			System.out.println("Which one you need to update...");
			System.out.println("1 . Loan type ");
			System.out.println("2. loan amount");
			int n=sc.nextInt();
			switch(n) {
			case 1:
				System.out.println("Enter loan type to Update....");
				loan.setLoan_type(sc.next());
				break;
			case 2:
				System.out.println("Enter loan amount to update");
				loan.setLoan_amount(sc.nextDouble());
				break;
			default:
				System.out.println("Enter valid choice.....");
			}
			et.begin();
			em.merge(loan);
			et.commit();
			System.out.println("Updated Successfully.....");
		}
		else {
			System.out.println("***** What ever you are entering the loan id is not presented *****");
		}
	}
	public static void deleteLoan() {
		EntityManager em=receiveEntityManager();
		EntityTransaction et=em.getTransaction();
		System.out.println("enter Which loan id you need to delete .....");
		Loan loan=em.find(Loan.class, sc.nextInt());
		if(loan!=null) {
			et.begin();
			em.remove(loan);
			et.commit();
		}
	}
	public static void fetchAllLoanRecords() {
		EntityManager em=receiveEntityManager();
		Query query=em.createQuery("select l from Loan l");
		List<Loan> loans=query.getResultList();
		if(loans!=null) {
			for(Loan loan:loans) {
				System.out.println("---------- Loan -------------");
				System.out.println("Loan id : "+loan.getLoanId());
				System.out.println("loan Type : "+loan.getLoan_type());
				System.out.println("loan amount : "+loan.getLoan_amount());
				Branch branch=loan.getBranch_loan();
				System.out.println("-------------  Branch  ------------");
				System.out.println("Branch Id : "+branch.getBranch_id());
				System.out.println("Branch Name : "+branch.getName());
				System.out.println("Branch Address : "+branch.getAddress());
				System.out.println("-------------------------------------");
				List<Customer> customers=loan.getCustomer();
				for(Customer customer:customers) {
					System.out.println("---------- Customers -----------");
					System.out.println("customer Id : "+customer.getCust_id());
					System.out.println("Customer name : "+customer.getName());
					System.out.println("customer address : "+customer.getAddress());
					System.out.println("Customer Phone Number : "+customer.getPhone());
				}
				
			}
		}
	}
}
