package assignment;

public class Task3CountEvenNo {
	public static void main(String[] args) {
		
		
		int[] arr= {10,20,30,40,50,60,70,80,90,100};
		int Count = 0;//locally initialize value
		
		for(int i=0; i<arr.length; i++){//where it is goes
			if(arr[i] % 2 == 0) { //if value is even
				Count++; //increment counter
				
			}
			
			
		}
		System.out.println("count Even no: "+ Count);
		
	}

}
