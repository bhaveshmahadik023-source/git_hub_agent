import java.util.*;

class Demo{
	public static void main(String[]args){
		int arr []={4,5};
			
		for(int i=0;i<arr.length;i++){
				for(int j=0;j<arr.length-1;j++){
					if(arr[j]<arr[j+1]){
						int remove = arr[j+1];
						arr[j+1]=arr[j];
						arr[j]=remove;
				}
			}
		}
		System.out.println(Arrays.toString(arr));
	}
}