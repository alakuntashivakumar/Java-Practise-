package javabasic;

import java.util.*;
public class Bit4 {

	public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
int oper=sc.nextInt();
int n=5;
int pos=1;

int bitMask=1<<pos;

if(oper==1) {
	int newNumb=bitMask | n;
	System.out.println(newNumb);
}
else {
	int notBitMask= ~(bitMask);
	
	int newnumb1=notBitMask & n;
	
	System.out.println(newnumb1);
}

		
	}

}
