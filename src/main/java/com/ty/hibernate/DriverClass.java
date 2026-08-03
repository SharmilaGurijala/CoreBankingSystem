package com.ty.hibernate;

import java.util.Scanner;

public class DriverClass {
	static Scanner sc = new Scanner(System.in);
    public static void manageBanks() {
        while (true) {
            System.out.println("=== MANAGE BANKS 💻 ===");
            System.out.println("1. Create Bank 🏦");
            System.out.println("2. View All Banks");
            System.out.println("3. Update Bank");
            System.out.println("4. Delete Bank");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    CRUDOperationsOnBank.insertBank();
                    break;
                case 2:
                    CRUDOperationsOnBank.fetchAllBankRecords();
                    break;
                case 3:
                    CRUDOperationsOnBank.updateBank();
                    break;
                case 4:
                    CRUDOperationsOnBank.deleteRecord();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
    public static void manageBranches() {
        while (true) {
            System.out.println("=== MANAGE BRANCHES ===");
            System.out.println("1. Create Branch");
            System.out.println("2. View All Branches");
            System.out.println("3. Update Branch");
            System.out.println("4. Delete Branch");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    CRUDOperationsOnBranch.insertBranch();
                    break;
                case 2:
                    CRUDOperationsOnBranch.fetchAllBranchRecords();
                    break;
                case 3:
                    CRUDOperationsOnBranch.updateBranch();
                    break;
                case 4:
                    CRUDOperationsOnBranch.deleteBranch();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
    public static void manageCustomers() {
        while (true) {
            System.out.println("=== MANAGE CUSTOMERS ===");
            System.out.println("1. Create Customer");
            System.out.println("2. View All Customers");
            System.out.println("3. Update Customer");
            System.out.println("4. Delete Customer");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    CRUDOperationsOnCustomer.insertCustomer();
                    break;
                case 2:
                    CRUDOperationsOnCustomer.fetchAllCustomerRecord();
                    break;
                case 3:
                    CRUDOperationsOnCustomer.updateCustomer();
                    break;
                case 4:
                    CRUDOperationsOnCustomer.deleteCustomer();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
    
    public static void manageAccounts() {
        while (true) {
            System.out.println("=== MANAGE ACCOUNTS ===");
            System.out.println("1. Create Account");
            System.out.println("2. View All Accounts");
            System.out.println("3. Update Account");
            System.out.println("4. Delete Account");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    CRUDOperationsOnAccount.createAccount();
                    break;
                case 2:
                    CRUDOperationsOnAccount.fetchAllAccountRecords();
                    break;
                case 3:
                    CRUDOperationsOnAccount.updateAccount();
                    break;
                case 4:
                    CRUDOperationsOnAccount.deleteAccountRecord();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
    
    public static void manageLoans() {
        while (true) {
            System.out.println("=== MANAGE LOANS ===");
            System.out.println("1. Create Loan");
            System.out.println("2. View All Loans");
            System.out.println("3. Update Loan");
            System.out.println("4. Delete Loan");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    CRUDOperationsOnLoan.createLoan();
                    break;
                case 2:
                    CRUDOperationsOnLoan.fetchAllLoanRecords();
                    break;
                case 3:
                    CRUDOperationsOnLoan.updateLoan();
                    break;
                case 4:
                    CRUDOperationsOnLoan.deleteLoan();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
    
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int choice = 0;
		while (true) {
			System.out.println("*****  MAIN MENU 💻 *****");
			System.out.println("1. Manage Banks 🏦");
			System.out.println("2. Manage Branches 📍");
			System.out.println("3. Manage Customers 👥");
			System.out.println("4. Manage Accounts 🧾");
			System.out.println("5. Manage Loans 🔃");
			System.out.println("6. Exit");
			System.out.print("Enter your choice: ");
			choice = sc.nextInt();
			switch (choice) {
			case 1:
				manageBanks();
				break;
			case 2:
				manageBranches();
				break;
			case 3:
				manageCustomers();
				break;
			case 4:
				manageAccounts();
				break;
			case 5:
				manageLoans();
				break;
			case 6:
				System.exit(0);
			default:
				System.out.println("Invalid choice.");
			}
		}
	}

}
