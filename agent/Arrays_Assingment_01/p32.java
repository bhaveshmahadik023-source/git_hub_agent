//cubes

import java.util.*;

class Demo{
	public static void main(String[]args){
		int arr []= {1,2,3,4,6,7,8,9,8};
		
		for(int i=0;i<arr.length;i++){
			arr[i]=arr[i]*arr[i]*arr[i];
			
	
		}
		System.out.println(Arrays.toString(arr));
	}
}