package com.ty.hibernate;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class CRUDOperationsOnBranch {
	public static Scanner sc=new Scanner(System.in);
	public static EntityManager receiveEntityManager() {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("sharmi");
		EntityManager em=emf.createEntityManager();
		return em;		
	}
	public static void insertBranch() {
		EntityManager em=receiveEntityManager();
		EntityTransaction et=em.getTransaction();
		System.out.println("enter Which bank id you need to develop....");
		Bank bank=em.find(Bank.class, sc.nextInt());
		if(bank!=null) {
			System.out.println("How many Branches You want to Open....");
			int n=sc.nextInt();
			for(int i=0;i<n;i++) {
				Branch branch=new Branch();
//				System.out.println("enter Branch id : ");
//				branch.setBranch_id(sc.nextInt());
				System.out.println("Enter Branch Name : ");
				branch.setName(sc.next());
				System.out.println("Enter Branch Address : ");
				branch.setAddress(sc.next());
				branch.setBank(bank);
				et.begin();
				em.persist(branch);
				et.commit();
				
			}
			System.out.println("Records Inserted.....");			
		}
		else
			System.out.println("***** What ever you are entering the bank id is not presented ,Please create the bank with specified Id *****");
	}
	public static void updateBranch() {
		EntityManager em=receiveEntityManager();
		EntityTransaction et=em.getTransaction();
		System.out.println("enter Which branch id you need to update....");
		Branch branch=em.find(Branch.class, sc.nextInt());
		if(branch!=null) {
			System.out.println("Which one you want to Update....");
			System.out.println("1.To update Name");
			System.out.println("2.To Update address");
			int n=sc.nextInt();
			switch(n) {
			case 1:
				System.out.println("Enter branch name to Update");
				branch.setName(sc.next());
				break;
			case 2:
				System.out.println("Enter branch address to Update");
				branch.setAddress(sc.next());
				break;
			default:
				System.out.println("Enter valid choice");
			}
			et.begin();
			em.merge(branch);
			et.commit();
			System.out.println("Record successfully Updated......");
						
		}
		else
			System.out.println("***** Record is not presented on that Branch Id.... *****");
		
	}
	public static void deleteBranch() {
		EntityManager em=receiveEntityManager();
		EntityTransaction et=em.getTransaction();
		System.out.println("enter Which branch id you need to delete....");
		Branch branch=em.find(Branch.class, sc.nextInt());
		if(branch!=null) {
			et.begin();
			em.remove(branch);
			et.commit();
			System.out.println("Branch successfully Deleted....");
		}
		else
			System.out.println("***** Record is not presented on that Branch Id.... *****");
		
	}
	public static void fetchAllBranchRecords() {
		EntityManager em=receiveEntityManager();
		Query query=em.createQuery("select br from Branch br");
		List<Branch> branches=query.getResultList();
		if(branches!=null) {
			for(Branch branch:branches) {
				System.out.println("-------------  Branch  ------------");
				System.out.println("Branch Id : "+branch.getBranch_id());
				System.out.println("Branch Name : "+branch.getName());
				System.out.println("Branch Address : "+branch.getAddress());
				Bank bank=branch.getBank();
				System.out.println("------------- Bank ------------");
				System.out.println("Bank id : "+bank.getCode());
				System.out.println("Bank name : "+bank.getName());
				System.out.println("Bank Address : "+bank.getAddress());
				List<Account> accounts=branch.getAccount();
				System.out.println("------------ Accounts ----------");
				for(Account account:accounts) {
					System.out.println(" account id : "+account.getAccount_id());
					System.out.println("Account type : "+account.getAcc_type());
					System.out.println("Account balance : "+account.getBalance());
					System.out.println("--------------------------------------------------");
				}
				List<Loan> loans=branch.getLoans();
				System.out.println("---------- Loan -------------");
				for(Loan loan:loans) {
					
					System.out.println("Loan id : "+loan.getLoanId());
					System.out.println("loan Type : "+loan.getLoan_type());
					System.out.println("loan amount : "+loan.getLoan_amount());
					System.out.println("----------------------------------------------");
				}
				
			}
			
		}
		else
			System.out.println("***** Record is not presented on that Branch Id.... *****");
		
	}
}
