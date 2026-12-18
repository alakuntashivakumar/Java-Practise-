package javabasic;

import java.util.*;
public class Array2 {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in); //to read input from the keyboard//
		System.out.println("Enter the size of array:" );

		int n=sc.nextInt();                //reads the input and stores it in the n//    
		
		 
		int arr[]=new int[n];
		
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		
		for(int i=0;i<n;i++) {
			System.out.println(arr[i]);  //if we print arr[] then it prints the addres in the memory location of arr.
		
 		}
		
	}

}
