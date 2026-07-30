//. Find average


class Demo{
	public static void main(String[]args){
		int arr []={10,20,30};
		int sum=0;
		int count=0;
		for(int i=0;i<arr.length;i++){
			sum=sum+arr[i];
			count++;
		}	
		System.out.println(sum/count);	
	}
}