package javabasic;

public class StingBilder {
public static void main(String args[]) {
	StringBuilder sb=new StringBuilder("Tony");
	
	System.out.println(sb);
	
	System.out.println(sb.charAt(2));
	sb.setCharAt(2,'s');
	sb.insert(2,'s');
	sb.delete(2,4);
	System.out.println(sb);
	sb.append('s');
	System.out.println  (sb);
	System.out.println(sb.length());

}
}
