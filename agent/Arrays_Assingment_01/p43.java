//Print common elements

import java.util.*;


class Demo{
	public static void main(String[]args){
		int arr [] ={1,2,3,6,4};
		int arr1 [] ={1,2,5,3,4};
		int count=0;
		for(int i=0;i<arr.length;i++){
			count=0;
			for(int j=0;j<arr1.length;j++){
				if(arr[i]==arr1[j]){
					System.out.println(arr[i]);
				}
			}
		}
	}
}