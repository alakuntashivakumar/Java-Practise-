package javabasic;

public class Rec3 {
	public static void printSum(int i,int n,int sum) {
		if(i==n) {
			sum=sum+i;
			System.out.println(sum);
			return;
		}
		printSum(i+1,n,sum+i);
		System.out.println(i);
	}
	public static void main(String args[]) {
		printSum(1,5,0);
	}
}
