package javabasic;

import java.util.*;
public class Array3 {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
	System.out.print("enter the size of an array;");
	
	int n=sc.nextInt();
	int c=sc.nextInt();
	 
	int arr[]=new int[n];
	
	for(int i=0;i<n;i++) {
		arr[i]=sc.nextInt();
	}
	for(int i=0;i<n;i++) {
		if(arr[i]==c) {
			System.out.print(i);
		}
	}
	
	}

}
