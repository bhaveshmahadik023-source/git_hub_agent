import java.util.*;

class Demo{
	public static void main(String[]args){
		int arr []={1,5,5,4,8,5,5,6};
			
		int mid= (arr.length-1)/2;

		for(int i=mid+1;i<arr.length;i++){
			System.out.println(arr[i]);	
		}
	}
}