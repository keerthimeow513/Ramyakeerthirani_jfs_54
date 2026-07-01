package com.java.dsa;
public class Employe {
int empid;
String empname;
int empaddress;
public Employe(int empid, String empname, int empaddress) {
	this.empid = empid;
	this.empname = empname;
	this.empaddress = empaddress;
}
@Override
public String toString() {
	return "Employe [empid=" + empid + ", empname=" + empname + ", empaddress=" + empaddress + "]";
}
}
