// second Largest element

class Demo{
	public static void main(String[]args){
		int arr []={53,47,58,15,26,9,12,23,35,8,28};
		int max=arr[0];
		for(int i=0;i<arr.length-1;i++){
			if(arr[i+1]>max){
				max=arr[i+1];
			}
		}
		int second=arr[0];
		for(int i=0;i<arr.length-1;i++){
			if(arr[i+1]>second && arr[i+1]<max){
				second=arr[i+1];
			}
		}
		System.out.println(second);	
	}
}