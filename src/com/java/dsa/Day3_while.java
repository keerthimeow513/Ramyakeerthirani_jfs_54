package com.java.dsa;
import java.util.Scanner;
public class Day3_while {
	public static void main(String[] args) {
		   Scanner sc=new Scanner(System.in);
		    String password="";
		    while(!password.equals("keerthi"))
		    {
		    	System.out.println("enter pass");
		    	password=sc.nextLine();
		    }
           System.out.println("login succes");
	}

}
