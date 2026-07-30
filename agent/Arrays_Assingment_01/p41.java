//Rotate left by 1
import java.util.*;


class Demo{
	public static void main(String[]args){
		int arr [] ={1,2,3,4};
		int save=arr[0];
		int i=0;
		for(i=0;i< arr.length-1;i++){
			arr[i]=arr[i+1];

		}
		arr[i]=save;
		System.out.println(Arrays.toString(arr));
	}
}