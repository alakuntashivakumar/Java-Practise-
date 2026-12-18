package javabasic;

public class Rec2 {
	
	public static void printNumb(int n) {
		
		if(n==5) {
			System.out.println(n);
			return;
		}
		
		System.out.println(n);
		printNumb(n+1);
	}

	public static void main(String[] args) {
		int n=1;
printNumb(n);
	}

}
