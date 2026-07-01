package com.java.dsa;

public class TraverseDemo {

	public static void main(String[] args) {
    int arr[]= {12,10,50,5,3};//maxium element
      int max=arr[0];   
    for(int i=1;i<arr.length;i++)
    {  
    if(arr[i]>max) {
      max=arr[i];
    }
  
    }
    System.out.println(max);
	}

}
