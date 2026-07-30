import java.util.*;

class Demo{
	public static void main(String[]args){
		Scanner b1 = new Scanner(System.in);
		
		System.out.print("enter the length of array: ");
		int length =b1.nextInt();
		
		int arr []=new int[length];
		System.out.print("enter target:");
		int target =b1.nextInt();
	
		for(int i=0;i<arr.length;i++){
			arr[i]=b1.nextInt();
		}
		System.out.println(Arrays.toString(arr));
		boolean is_fount=false;

		for(int i=0; i<arr.length;i++){
			if(arr[i]==target){
				is_fount=true;
				break;
			}
		}
		if(is_fount){
			System.out.println("found");
		}else{
			System.out.println("not found");
		}
	}
}