package com.java.dsa;
public class TargetValue {
	public static void main(String[] args) {
    int arr[]= {10,20,30,77};
    int target=30;
    boolean found=false;
    for(int num:arr)
    {
    	if(num==target)
    	{
    		found=true;
        	break;	
    	}
    }
    System.out.println(found ? "found" : "notfound");
	}
}
