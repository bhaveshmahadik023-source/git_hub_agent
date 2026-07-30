//Move zeros to beginning

import java.util.*;

class Demo{
	public static void main(String[]args){
		int arr []= {1,2,0,5,0,5,0,6};
		
		for(int i=0;i<arr.length;i++){
			for(int j=0;j<arr.length-1 ;j++){
				if(arr[j]!=0){
					int remove = arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=remove;
				}
			}
		}
		System.out.println(Arrays.toString(arr));
	}
}