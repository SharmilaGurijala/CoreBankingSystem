package com.ty.hibernate;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class CRUDOperationsOnBank {
	public static Scanner sc=new Scanner(System.in);
	public static EntityManager receiveEntityManager() {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("sharmi");
		EntityManager em=emf.createEntityManager();
		return em;		
	}
	
	public static void insertBank() {
		EntityManager em=receiveEntityManager();
		EntityTransaction et=em.getTransaction();
		Bank bank=new Bank();
//		System.out.println("Enter bank code :");
//		bank.setCode(sc.nextInt());
		System.out.println("Enter bank Name : ");
		bank.setName(sc.next());
		System.out.println("Enter bank Address : ");
		bank.setAddress(sc.next());
		et.begin();
		em.persist(bank);
		et.commit();
		System.out.println("data saved SuccessFully......");
	}
	public static void updateBank() {
		EntityManager em=receiveEntityManager();
		EntityTransaction et=em.getTransaction();
		System.out.println("Enter which id You want to update.....");
		Bank bank1=em.find(Bank.class,sc.nextInt());
		if(bank1!=null) {
			System.out.println("Which one you want to Update address or bank");
			System.out.println("1.To update Address.");
			System.out.println("2.To Update Bank name");
			System.out.println("3.To Update both address and name");
			int n=sc.nextInt();
			switch(n) {
			case 1:
				System.out.println("Enter address to update");
				bank1.setAddress(sc.next());
				break;
			case 2:
				System.out.println("Enter Bank name to update");
				bank1.setName(sc.next());
				break;
			case 3:
				System.out.println("Enter address to update");
				bank1.setAddress(sc.next());
				System.out.println("Enter Bank name to update");
				bank1.setName(sc.next());
				break;
			default:
				System.out.println("Enter valid Choice");
				
			}
			et.begin();
			em.merge(bank1);
			et.commit();
			System.out.println("data Updated SuccessFully......");
		}
		else
			System.out.println("No record found on this id......");
	}
	public static void fetchAllBankRecords() {
		EntityManager em=receiveEntityManager();
		Query query=em.createQuery("Select b from Bank b");
		List<Bank> banks=query.getResultList();
		if(banks!=null) {
			for(Bank bank1:banks) {
				System.out.println("----------  Bank  ----------");
				System.out.println("Bank id : "+bank1.getCode());
				System.out.println("Bank Name : "+bank1.getName());
				System.out.println("Bank address : "+bank1.getAddress());
				List<Branch> branch=bank1.getBranch();
				for(Branch b: branch) {
					System.out.println("-------------  Branch  ------------");
					System.out.println("Branch Id : "+b.getBranch_id());
					System.out.println("Branch Name : "+b.getName());
					System.out.println("Branch Address : "+b.getAddress());
				}
			}
		}
		else {
			System.out.println("No record found on this id");
		}
	}
	public static void deleteRecord() {
		EntityManager em=receiveEntityManager();
		EntityTransaction et=em.getTransaction();
		System.out.println("Enter which id You want to delete.....");
		Bank bank1=em.find(Bank.class,sc.nextInt());
		if(bank1!=null) {
			et.begin();
			em.remove(bank1);
			et.commit();
			System.out.println("Record Deleted Successfully......");
		}
		else {
			System.out.println("No record found on this id");
		}
	}
	

}
