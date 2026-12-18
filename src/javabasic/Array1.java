package javabasic;

public class Array1 {

	public static void main(String[] args) {

		int arr[]= new int[]{2,4,6,8,10,12};
		//or int arr[]={2,4,6,8,10,12};	
		
		
		/*arr[0]=2;
		arr[1]=4;
		arr[2]=6;
		arr[3]=8;
		arr[4]=10;
		arr[5]=12; 
		 */
		
		
		
		System.out.println("array of index 1 is "+""+ arr[1]);
		System.out.println(arr.length);
		
		for (int i=0;i<arr.length; i++) {
			System.out.print(arr[i]);
		}
		
	}

}
