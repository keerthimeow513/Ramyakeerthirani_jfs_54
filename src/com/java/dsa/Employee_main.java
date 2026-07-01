package com.java.dsa;

public class Employee_main {

	public static void main(String[] args) {
		Employe emp1=new Employe(123,"kkeerthi",34);
		Employe emp2=new Employe(123,"kkeerthi",34);
		Employe emp3=new Employe(123,"kkeerthi",34);
		Employe em[]= {emp1,emp2,emp3};
		for(Employe e: em)
		{
			System.out.println(e);
		}
		}
}
