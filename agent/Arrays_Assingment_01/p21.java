import java.util.*;

class Demo{
	public static void main(String[]args){
		int arr []={1,2,3,4};
		
		int j=arr.length-1;
		int i=0;
		
		while(i<j){
			int remove=arr[j];
			arr[j]=arr[i];
			arr[i]=remove;
		i++;
		j--;
		}
		System.out.println(Arrays.toString(arr));
	}
}