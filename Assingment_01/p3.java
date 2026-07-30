import java.util.*;
class Demo{

	public static void main(String[]args){
		Scanner key = new Scanner(System.in);
		System.out.print("give length:");
		int length =key.nextInt();
			
		int arr [] = new int[length];
		int j=arr.length-1;

		for(int i=length;i>=1;i--){
			arr[j]=i*10;
		j--;
		}
		System.out.println(Arrays.toString(arr));	
	}
}