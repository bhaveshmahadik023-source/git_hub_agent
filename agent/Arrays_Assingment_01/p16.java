// smallest element

class Demo{
	public static void main(String[]args){
		int arr []={5,3,1};
		int min=arr[0];
		for(int i=0;i<arr.length-1;i++){
			if(arr[i+1]<min){
				min=arr[i+1];
			}
		}
		System.out.println(min);	
	}
}