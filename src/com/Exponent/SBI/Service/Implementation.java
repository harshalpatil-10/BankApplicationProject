package com.Exponent.SBI.Service;

import java.util.Scanner;
import com.Exponent.SBI.Entity.Account;

public class Implementation implements AccountService {
	public static Account account = new Account();
	Scanner sc = new Scanner(System.in);

	@Override
	public void registerAccount() {
		account.setAccountno(60449757383l);
		System.out.println("Enter Name:");
		account.setAccountholdername(sc.nextLine());
		System.out.println("Enter Mobile No:");
		account.setMobileno(sc.nextLong());
		System.out.print("Enter Birthdate (dd mm yyyy): ");
		int day = sc.nextInt();
		int month = sc.nextInt();
		int year = sc.nextInt();
		int currentYear = 2025;
		int age = currentYear - year;

		if (age < 18) {
			System.out.println("You are " + age + " years old.");
			System.out.println("Sorry! You must be above 18 to create an account.");
			return;
		}

		System.out.println("Age Verified: " + age + " years");
		System.out.println("Enter Aadhar No:");
		account.setAadharno(sc.nextLong());
		System.out.println("Enter Pancard No:");
		account.setPancardno(sc.next());
		System.out.println("Enter Initial Deposit Amount:");
		account.setAccbalance(sc.nextDouble());
	}

	@Override
	public void displayAccountDetails() {
		System.out.println("---Account Details---");
		System.out.println("Account No:" + account.getAccountno());
		System.out.println("Name:" + account.getAccountholdername());
		System.out.println("Mobile No:" + account.getMobileno());
		System.out.println("Aadhar No:" + account.getAadharno());
		System.out.println("Pancard No:" + account.getPancardno());
		System.out.println("Account Balance:" + account.getAccbalance());

	}

	@Override
	public void withdrawMoney() {
		System.out.println("Enter Amount to be Withdrawn:");
		double withdraw = sc.nextInt();
		double total = account.getAccbalance() - withdraw;
		account.setAccbalance(total);
		System.out.println("Your Withdrawn Amount is:" + withdraw);
		System.out.println("Balance:" + total);

	}

	@Override
	public void depositMoney() {
		System.out.println("Enter Amount to be Deposited:");
		double deposit = sc.nextDouble();
		double total = deposit + account.getAccbalance();
		account.setAccbalance(total);
		System.out.println("Your Deposited Amount is:" + deposit);
		System.out.println("Balance:" + total);
	}

	@Override
	public void updateAccountDetails() {

	}

	@Override
	public void displayUpdatedAccountDetails() {
		System.out.println("---Updated Account Details---");
		System.out.println("Account No:" + account.getAccountno());
		System.out.println("Name:" + account.getAccountholdername());
		System.out.println("Mobile No:" + account.getMobileno());
		System.out.println("Aadhar No:" + account.getAadharno());
		System.out.println("Pancard No:" + account.getPancardno());
		System.out.println("Balance:" + account.getAccbalance());

	}

	@Override
	public void displayAccountBalance() {
		System.out.println("Balance:" + account.getAccbalance());

	}

}
