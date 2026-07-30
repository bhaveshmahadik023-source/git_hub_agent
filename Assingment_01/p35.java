//Print unique elements

import java.util.*;

class Demo{
	public static void main(String[]args){
		
	int arr []= {1,5,4,1,35,7,35,5,3,5,1,4,6,7};
	int max=0;
	for(int i=0 ; i<arr.length ; i++){
		if(arr[i]>max){
			max=arr[i];
		}	
	}
	System.out.println(max);

	int arr1 []=new int[max+1];

	System.out.println(Arrays.toString(arr1));
		
	for(int i=0; i<arr.length;i++){
		arr1[arr[i]]++;	
	}

	System.out.println(Arrays.toString(arr1));
	int count=0;
	for(int i=0; i<arr1.length; i++){
		if(arr1[i]==1){
			System.out.println(i+":"+arr1[i]);
		}	
	}

	}
}