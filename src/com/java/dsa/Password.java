package com.java.dsa;
import java.util.Scanner;
public class Password {
	      public static void main(String[] args)
	      {
	    Scanner sc=new Scanner(System.in);	    
	    System.out.println("enter user name:");
	    String username=sc.next();	    
	    System.out.println("pass");
	    String password=sc.next();
	    
	   if(username.equals("keerthi") && password.equals("keerthi1233")){
	       System.out.println("login done");
	   }
	      else{
	          System.out.println("sorry invalid---!");
	      } 
	    }
	}
