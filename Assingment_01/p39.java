//Separate even and odd

class Demo{
	public static void main(String[]args){

		int arr [] ={12,6,4,8,5,3,8};
		for(int i=0;i<arr.length;i++){
			if(arr[i]%2==0){
				System.out.println("even"+":"+arr[i]);
			}else{
				System.out.println("odd"+":"+arr[i]);
			}
		}	
	}
}