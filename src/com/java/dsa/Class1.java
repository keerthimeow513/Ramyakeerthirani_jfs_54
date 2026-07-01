package com.java.dsa;

public class Class1 {
           int a=56;
           static int b=45;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
          int a=60;
          Class1 obj1=new Class1();
          System.out.println(""+Class1.b);//calling static properties
          System.out.println(a);
          System.out.println(obj1.a);
	}

}
