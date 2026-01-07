package com.view;
import java.util.Scanner;
import com.controller.BankingController;
public class BankingManagementSystem {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        BankingController controller = new BankingController();

        while (true) {
        	System.out.println("*****************************************"); 
        	System.out.println("*****************************************"); 
        	System.out.println("**WELCOME TO BANKING MANAGEMENT SYSTEM***"); 
        	System.out.println("*****************************************"); 
        	System.out.println("*****************************************"); 
        	System.out.println("*********** 1. Create Customer **********"); 
        	System.out.println("*********** 2. Create Account ***********"); 
        	System.out.println("*********** 3. Deposit Amount ***********"); 
        	System.out.println("*********** 4. Withdraw Amount ***********"); 
        	System.out.println("*********** 5. Chect Balance ************"); 
        	System.out.println("*********** 6. View All Accounts ********"); 
        	System.out.println("**************** 7. EXIT ****************"); 
        	System.out.println("*****************************************"); 
        	System.out.println("*****************************************");
        	
        	System.out.println("Enter the Operation Value:");

            int choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                	System.out.println("Enter customer id:");
                	int id = scanner.nextInt();
                	System.out.println("Enter customer name:");
                	String name = scanner.next();
                	controller.createCustomer(id, name);
                    break;
                    
                case 2:
                	System.out.println("Enter Account type:");
                	String acc_type = scanner.next();
                	System.out.println("Enter Account number:");
                	String acc_number = scanner.next();
                	System.out.println("Enter Customer id:");
                	int cus_id = scanner.nextInt();
                	System.out.println("Enter initial balance:");
                	double balance = scanner.nextDouble();
                	controller.createAccount(acc_type, acc_number, cus_id, balance);
                    break;
                    
                case 3:
                	System.out.println("Enter Account Number:");
                	String dep_acc_number = scanner.next();
                	System.out.println("Enter Amount:");
                	double dep_amount = scanner.nextDouble();
                	controller.deposit(dep_acc_number, dep_amount);
                    break;
                    
                case 4:
                	System.out.println("Enter Account Number:");
                	String wd_acc_number = scanner.next();
                	System.out.println("Enter Amount:");
                	double wd_amount = scanner.nextDouble();
                	controller.withdraw(wd_acc_number, wd_amount);
                    break;
                    
                case 5:
                	System.out.println("Enter Account Number:");
                	String chk_acc_number = scanner.next();
                	controller.checkBalance(chk_acc_number);
                    break;
                    
                case 6:
                	controller.viewAccounts();
                	
                    break;
                case 7:
                	System.exit(0);
                	break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
