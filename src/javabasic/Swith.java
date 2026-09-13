package javabasic;

import java.util.Scanner;

public class Swith {

	public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
int button=sc.nextInt();

switch(button){
	
	case 1:	System.out.println(" YELLOW");
	break;
	case 2:System.out.println("ORANGE");
	break;
	case 3: System.out.println("RED");
	break;
	default:System.out.println("INVALID COlOR");
	
}


	}

}
