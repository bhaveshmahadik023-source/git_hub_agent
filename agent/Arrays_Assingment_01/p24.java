import java.util.*;

class Demo{
	public static void main(String[]args){
		int arr []={1,5,5,4,5,5,6};
			
		int mid= (arr.length-1)/2;

		for(int i=mid-1;i>=0;i--){
			System.out.println(arr[i]);	
		}
	}
}