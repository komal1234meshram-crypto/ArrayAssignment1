package assignment;

public class Task10CountNegativeNo {

	public static void main(String[] args) {
		int arr[]= {1,2,-3,4,-5};
		int NegativeNumber=0;
				
			for(int i=0; i<arr.length; i++) {
					if(arr[i]<0) {
						NegativeNumber++;
						
					}
			
			}
			System.out.println("count : "+ NegativeNumber);

	}

}
