package assignment;

public class Task5MaximumNoOfList {
	public static void main(String []args) {
		int arr[]= {12,7,66,89,56};
		
		int large= arr[0];
		for(int i=0; i<arr.length; i++) {
			if(arr[i]<large) {
				large = arr[i];
				
				
			}
		}
		System.out.println("Largest no is:" +large );
	}
}
