//. Print array elements line by line

import java.util.*;
class Demo{

	public static void main(String[]args){
		Scanner key = new Scanner(System.in);
		System.out.print("give length:");
		int length =key.nextInt();
			
		int arr [] = new int[length];
		
		System.out.println("enter element:");
		for(int i=0;i<arr.length;i++){
			arr[i]=key.nextInt();
		}
		for(int i=0;i<arr.length;i++){
			System.out.println(arr[i]+" ");
		}	
	}
}