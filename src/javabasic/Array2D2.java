package javabasic;

import java.util.*;
public class Array2D2 {

	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		int r=sc.nextInt();
		int c=sc.nextInt();
		int x1=sc.nextInt();

		int arr[][]=new int[r][c];
				
		for(int i=0;i<r;i++) {
			for(int j=0;j<c;j++) {
			 arr[i][j]=sc.nextInt();
			}
		}

		for(int i=0;i<r;i++) {
			for(int j=0;j<c;j++) {
				if(arr[i][j]==x1) {
					System.out.print(i+"," +j);				}
			}
		}
		
		  
	}
}
 