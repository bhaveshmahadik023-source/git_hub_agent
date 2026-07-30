// Largest element

class Demo{
	public static void main(String[]args){
		int arr []={10,20,3,5,6};
		int max=arr[0];
		for(int i=0;i<arr.length-1;i++){
			if(arr[i+1]>max){
				max=arr[i+1];
			}
		}
		System.out.println(max);	
	}
}