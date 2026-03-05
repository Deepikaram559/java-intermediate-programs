package Javaintermediateprograms;
import java.util.Scanner;

class Hdfc
{
	private int CustomerId;
	public String CustomerName;
	float balance=10000.0f;
	private String nomineeName;
	
	public void withdraw(float withdrawAmount)
	{
		balance=balance-withdrawAmount;
		System.out.println("Your Updated Balance is:"+ balance);
	}
	
	public void deposit(float depositAmount)
	{
		balance=balance+depositAmount;
		System.out.println("Your Updated Balance is: "+ balance);
	}
	
	public void nominee(String nomineeName)
	{
		System.out.println("Congrats!!!\nNominee is added successfully and the name is: "+ nomineeName);
	}
}

class HdfcMumbaibranch extends Hdfc
{
	
}


public class HdfcBanktest {

	private Object System;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Hdfc obj= new Hdfc();
				
		Scanner sc=new Scanner(System.in);
		System.out.println("Hey! Welcome to HDFC Banck, we are happy to help you!!!");
		System.out.println("Press 1 to view Balance:");
		System.out.println("Press 2 to withdraw:");
		System.out.println("Press 3 to deposit:");
		System.out.println("Press 4 for adding nominee to your account:");
		System.out.println("Press 5 for Exit");
		
		int choice;
		choice=sc.nextInt();
		System.out.println("Thank you! You have choosen option "+ choice);
		
		
		if(choice==1) 
		{
			System.out.println("Your Balance amount is: Rs "+ obj.balance);
		}
		
		else if(choice==2)
		{
			System.out.println("Please enter the amount you want to withdraw:");
			float withdrawAmount=sc.nextFloat();
			obj.withdraw(withdrawAmount);
		}
		else if(choice==3)
		{
			System.out.println("Please enter the amount you want to deposit: ");
			float depositAmount=sc.nextFloat();
			obj.deposit(depositAmount);
		}
		else if(choice==4) 
		{
			
			System.out.println("Enter the name you want to add as nominee:");
			String nomineeName=sc.next();	
			obj.nominee(nomineeName);
			
			
		}
	
		else if(choice==5)
		{
			System.out.println("Thankyou for using HDFC Bank service, We were happy to help you!! :) ");
		}
	}
	
	}

