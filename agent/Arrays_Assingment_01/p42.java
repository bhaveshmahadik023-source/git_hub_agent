//Rotate right by 1
import java.util.*;


class Demo{
	public static void main(String[]args){
		int arr [] ={1,2,3,4};
		int save=arr[arr.length-1];

		
		for(int i=arr.length-1;i>0;i--){
			arr[i]=arr[i-1];

		}

		arr[0]=save;
		System.out.println(Arrays.toString(arr));
	}
}