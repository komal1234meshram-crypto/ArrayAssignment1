package assignment;

public class Task2SumOfArray {
	public static void main(String []args) {
		
		int arr[]= {10,20,30,40,50,60,70,80,90,100};
		int sum = 0;//initial value locally
		for(int i=0; i<arr.length;i++) {
			sum=sum+arr[i];
		}
		
		System.out.println("sum = "+sum);
	}

}
