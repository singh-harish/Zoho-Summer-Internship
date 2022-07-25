public class Main {
	
	public static void merge(int[] arr, int start, int mid, int end){
		int x=start;
		int y=mid+1;
		int[] tmp= new int[end-start+1];
		int t=0;
		
		while(x<=mid && y<=end){
			if(arr[x] < arr[y]){
				tmp[t++]= arr[x++];
	        } 
			else{
				tmp[t++]= arr[y++];
			}
	    }

		while(x<=mid) tmp[t++]= arr[x++];
		while(y<=end) tmp[t++]= arr[y++];

		for(int m=start; m<=end; m++){
			arr[m]= tmp[m-start];
	    }
	}
	
	public static void mergeSort(int[] arr, int start, int end){
		if(start>=end) return;
		int mid= (start+end)/2;
		mergeSort(arr, start, mid);
		mergeSort(arr, mid+1, end);
		merge(arr, start, mid, end);
	}
	 
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {5,4,1,2,3,6,8,9,1,2,4};
        mergeSort(arr, 0, arr.length-1);
        for(int x: arr){
            System.out.print(x+" ");
        }
	}
}
