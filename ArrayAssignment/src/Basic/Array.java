package Basic;

public class Array {
	public static void main(String[]args) {
		//creating new array
//		int arr[] = new int[10]; //default value = 0
//		int []arr = new int[10];//a[] b[] c[]	
//		int[] arr = new int[10]; //int [] a b c d
		
		
		//initialization
//		arr[0]=10;
//		arr[1]=20;
//		arr[arr.length-1]=arr.length; 
		
		//1. 2 array declaration & initialization
		int arr[]= {10,20,30,40,50,60,70,80};
//		int arr[]=new int[] {10,20,30,40,50,60,70,80};
		
		//accessing element
		System.out.println("first element" +arr[0]);
		System.out.println("last element" +arr[arr.length-1]);
		
		//array iteration loop
		for(int i=0; i<arr.length; i++) {
			System.out.println(i + "Element "+arr[i]);
			}
		}

}
