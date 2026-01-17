package com.Exponent.SBI.Controller;

import java.util.Scanner;
import com.Exponent.SBI.Entity.Account;
import com.Exponent.SBI.Service.AccountService;
import com.Exponent.SBI.Service.Implementation;

public class AccountController {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		AccountService accountservice = new Implementation();

		while (true) {
			System.out.println("_________________________________");
			System.out.println("\tWELCOME TO SBI          |");
			System.out.println("________________________________|");

			System.out.println("------------ MENU---------------|");
			System.out.println("1.CREATE ACCOUNT                |");
			System.out.println("2.SHOW ACCOUNT DETAILS          |");
			System.out.println("3.WITHDRAW MONEY                |");
			System.out.println("4.DEPOSIT MONEY                 |");
			System.out.println("5.UPDATE ACCOUNT DETAILS        |");
			System.out.println("6.SHOW BALANCE                  |");
			System.out.println("7.SHOW UPDATED ACCOUNT DETAILS  |");
			System.out.println("8.EXIT                          |");
			System.out.println("________________________________|");
			System.out.println("\nEnter Your Choice From 1-8:");
			int choice = sc.nextInt();
			switch (choice) {
			case 1:
				accountservice.registerAccount();
				System.out.println("Select your account type(Savings/Current):");
				String type=sc.next();
				Implementation.account.setAccounttype(type);
				System.out.println("\nAccount Created Successfully!");System.out.println("Your Account Type is "+Implementation.account.getAccounttype());
				System.out.println("Your Account No is " + Implementation.account.getAccountno());
				break;
			case 2:
				accountservice.displayAccountDetails();
				break;
			case 3:
				accountservice.withdrawMoney();
				break;
			case 4:
				accountservice.depositMoney();
				break;
			case 5:
				accountservice.updateAccountDetails();
				 boolean backToMain = false;
				    while (!backToMain) {
				        System.out.println("\n---SELECT WHAT DO YOU WANT TO UPDATE---");
				        System.out.println("1.NAME");
				        System.out.println("2.MOBILE NO");
				        System.out.println("3.PANCARD");
				        System.out.println("4.AADHAR CARD");
				        System.out.println("5.EXIT");
				        System.out.print("\nEnter Your Choice From 1-5: ");

				        int ch = sc.nextInt();
				        switch (ch) {
				            case 1:
				                System.out.print("Enter Name: ");
				                Implementation.account.setAccountholdername(sc.next());
				                System.out.println("Name Updated Successfully!");
				                break;
				            case 2:
				                System.out.print("Enter Mobile No: ");
				                Implementation.account.setMobileno(sc.nextLong());
				                System.out.println("Mobile No Updated Successfully!");
				                break;
				            case 3:
				                System.out.print("Enter Pancard no: ");
				                Implementation.account.setPancardno(sc.next());
				                System.out.println("Pancard Updated Successfully!");
				                break;
				            case 4:
				                System.out.print("Enter Aadhar No: ");
				                Implementation.account.setAadharno(sc.nextLong());
				                System.out.println("Aadhar No Updated Successfully!");
				                break;
				            case 5:
				                System.out.println("---Returning to MAIN MENU---");
				                backToMain = true;   
				                break;
				            default:
				                System.out.println("INVALID CHOICE!");
				        }
				    }
				    break;
				
			case 6:
				accountservice.displayAccountBalance();

				break;
			case 7:
				accountservice.displayUpdatedAccountDetails();
				break;
			case 8:
				System.out.println("THANK YOU !");
				break;
			default:
				System.out.println("INVALID CHOICE!");
			}

		}

	}

}
