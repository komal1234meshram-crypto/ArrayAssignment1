package assignment;

public class CountEvenandOddNo {
	public static void main(String []args) {
		
		
		int arr[]= {10,20,30,40,50,60,70,80,90,100};
		int evenCount = 0;
		int oddCount = 0;
		
		for(int i=0; i<arr.length; i++) {
			if(arr[i]%2==0) {
				evenCount++;
				
			}
			else {
				oddCount++;
			}
			
			
		}
		System.out.println("count Even Numbers : "+ evenCount);
		System.out.println("count no odd:"+ oddCount);
		
		
	}

}
