package com.java.dsa;
import java.util.Scanner;
public class Bank {
	public static void main(String[] args) {
		    Scanner sc=new Scanner(System.in);
		    int bal=7000;
		    System.out.println("enter the amount to withdraw");
		    int withdraw=sc.nextInt();
		    
		    if(withdraw<=bal)
		    {
		    	System.out.println("withdraw successfull");
		    }
		    else {
		    	System.out.println("withdraw un-successfull cause less money");
		    }

	}

}
