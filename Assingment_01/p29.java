//replace negative with 1
import java.util.Arrays;
class Demo{
	public static void main(String[]args){
		int arr []= {1,2,-3,4,6,-7,8,-9,-8};
		
		for(int i=0;i<arr.length;i++){
			if(arr[i]<0){
				arr[i]=1;
			}
		}
		System.out.println(Arrays.toString(arr));
	}
}