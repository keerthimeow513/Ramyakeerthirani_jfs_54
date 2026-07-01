package com.java.dsa;
public class PolyMor {//many forms-->1)compile-->method overloading 2)run time-->method overriding
//compile time poly(mthd overloading)
	String a;
	int b;
	void display(String a)
	{
		this.a=a;
		System.out.println("a"+this.a);
	}
}
class B extends PolyMor
{
	void display(int b)
	{
		System.out.println("b");
	}
}
 class Main
{
public static void main(String[] args) {
	System.out.println("hiii");
	B ob=new B();
	ob.display("keert");
	ob.display(78);
}
}

