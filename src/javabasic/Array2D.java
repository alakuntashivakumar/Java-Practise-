package javabasic;

import java.util.*;
public class Array2D {

	public static void main(String[] args) {

		
		int arr[][]=new int[2][2];
		arr[0][0]=20;
		arr[0][1]=22;
		arr[1][0]=23;
		arr[1][1]=24;
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
				System.out.print(arr[i][j]+" ");

			}
		}
		
		
	}

}
