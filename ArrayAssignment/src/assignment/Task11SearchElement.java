package assignment;

public class Task11SearchElement {

	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5};
		int Search =4;
		for(int i=0; i<arr.length; i++) {
			if(Search==arr[i]) {
				Search++;
				//System.out.println("Element Found");
				
			}
			//else {
				//System.out.println("not found");
			//}
			System.out.println("Element Found"+ Search);
		}
	}

}
