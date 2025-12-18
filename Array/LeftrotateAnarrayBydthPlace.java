package Array;

import java.util.Arrays;

public class LeftrotateAnarrayBydthPlace {
	public static void main(String[] args) {
		int arr[]  = {3,2,4,5, 6 , 7,8};
		int d = 3;
		int []res = RotateByDthplace(arr,d);
	
		System.out.println(Arrays.toString(arr));
					
	}
	
	static int[] RotateByDthplace(int arr[], int k)
	{
		int n = arr.length;
		 k = k%n;
//		int[] temp = new int[k];
//		
//		for(int i=0;i<k;i++)
//		{
//			temp[i] =arr[i];
//		}
//		
//		for(int i=k;i<n;i++)
//		{
//			arr[i-k] =arr[i];
//		}
//		
//		int j=0;
//		for(int i=n-k;i<n;i++)
//		{
//			arr[i] = temp[j++];
//		}
//		
//		
//		return arr; O(d)+O(n-d)+O(d)
		
		reverse(arr, 0, k-1);
		
		reverse(arr, k, n-1);
		
		reverse(arr, 0, n-1);
		return arr;
		
	}
	
	static void reverse(int []arr, int start, int end)
	{
		while(start<end)
		{
			int temp=  arr[start];
			
			arr[start] = arr[end];
			arr[end] = temp;
			
			start++;
			end--;
		}
	}
}
