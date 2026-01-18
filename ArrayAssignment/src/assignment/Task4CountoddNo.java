package assignment;

public class Task4CountoddNo {

	public static void main(String[] args) {
		
		int arr[]= {67,20,30,89,50};
		int count=0;
		
		for(int i=0; i<arr.length; i++) {
			if(arr[i] % 2 != 0) {
				count++;
			}
			
		}
		System.out.println("count odd no:"+ count);
		

	}

}
