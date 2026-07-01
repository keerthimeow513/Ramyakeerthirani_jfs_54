package com.java.dsa;
//Enacp //Enacpusltiom
public class Test1 {
private int a=90;
private int b=89;
public void setId(int a)
{
	this.a=a;
}
public int getId()
{
	return b;
}
public static void main(String[] args) {
	Test1 t=new Test1();
	t.setId(45);
    System.out.println(t.getId());//accessing privat meember
}
}
