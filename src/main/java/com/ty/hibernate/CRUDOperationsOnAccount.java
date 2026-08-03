package com.ty.hibernate;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class CRUDOperationsOnAccount {
	public static Scanner sc=new Scanner(System.in);
	public static EntityManager receiveEntityManager() {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("sharmi");
		EntityManager em=emf.createEntityManager();
		return em;		
	}
	public static void createAccount() {
		EntityManager em=receiveEntityManager();
		EntityTransaction et=em.getTransaction();
		System.out.println("enter Which branch id you need to Open your account....");
		Branch branch=em.find(Branch.class, sc.nextInt());
		if(branch!=null) {
			System.out.println("How many accounts You want to Open....");
			int n=sc.nextInt();
			for(int i=0;i<n;i++) {
				Account account=new Account();
//				System.out.println("enter account id : ");
//				account.setAccount_id(sc.nextLong());
				System.out.println("Enter account type : ");
				account.setAcc_type(sc.next());
				System.out.println("Enter account balance : ");
				account.setBalance(sc.nextDouble());
				account.setBranch_account(branch);
				et.begin();
				em.persist(account);
				et.commit();
				
			}
			System.out.println("Records Inserted.....");			
		}
		else
			System.out.println("***** What ever you are entering the account id is not presented  *****");
	}
	
	public static void updateAccount() {
		EntityManager em=receiveEntityManager();
		EntityTransaction et=em.getTransaction();
		System.out.println("enter Which account id you need to update....");
		Account account=em.find(Account.class, sc.nextLong());
		if(account!=null) {
			System.out.println("Which one you want to Update....");
			System.out.println("1.To update account type");
			System.out.println("2.To Update balance");
			int n=sc.nextInt();
			switch(n) {
			case 1:
				System.out.println("Enter account type to Update");
				account.setAcc_type(sc.next());
				break;
			case 2:
				System.out.println("Enter account balance to Update");
				account.setBalance(sc.nextDouble());
				break;
			default:
				System.out.println("Enter valid choice");
			}
			et.begin();
			em.merge(account);
			et.commit();
			System.out.println("Record successfully Updated......");		
		}
		else
			System.out.println("***** Whatever you are entering the account id is not presented  *****");
	}
	public static void deleteAccountRecord() {
		EntityManager em=receiveEntityManager();
		EntityTransaction et=em.getTransaction();
		System.out.println("enter Which account id you need to delete....");
		Account account=em.find(Account.class, sc.nextLong());
		if(account!=null) {
			et.begin();
			em.remove(account);
			et.commit();
			System.out.println("Record deleted successfully.....");
			
		}
		else
			System.out.println("***** Whatever you are entering the account id is not presented  *****");

	}
	public static void fetchAllAccountRecords() {
		EntityManager em=receiveEntityManager();
		Query query=em.createQuery("select a from Account a");
		List<Account> accounts=query.getResultList();
		if(accounts!=null) {
			for(Account account:accounts) {
				System.out.println("----------------- Account --------------");
				System.out.println(" account id : "+account.getAccount_id());
				System.out.println("Account type : "+account.getAcc_type());
				System.out.println("Account balance : "+account.getBalance());
				Branch branch=account.getBranch_account();
				System.out.println("-------------  Branch  ------------");
				System.out.println("Branch Id : "+branch.getBranch_id());
				System.out.println("Branch Name : "+branch.getName());
				System.out.println("Branch Address : "+branch.getAddress());
				List<Customer> customers=account.getCustomers();
				for(Customer customer:customers) {
					System.out.println("---------- Customers -----------");
					System.out.println("customer Id : "+customer.getCust_id());
					System.out.println("Customer name : "+customer.getName());
					System.out.println("customer address : "+customer.getAddress());
					System.out.println("Customer Phone Number : "+customer.getPhone());
				}
			}
			
		}
		else
			System.out.println("***** Records are not presented.... *****");
		
	}
}
