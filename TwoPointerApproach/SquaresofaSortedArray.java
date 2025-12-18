package TwoPointerApproach;

import java.util.Arrays;

public class SquaresofaSortedArray {
public static void main(String[] args) {
		
		int [] arr  = {-4,-1,0,3,10};
		
		 int [] res = sqrtOfSortedArray(arr);
		 
		 System.out.println(Arrays.toString(res));
		
	}

private static int[] sqrtOfSortedArray(int[] arr) {
	// TODO Auto-generated method stub
	int start = 0;
	int end = arr.length-1;
	int res []  =new int [arr.length];
	int index= arr.length-1;
	while(start<=end)
		
	{
		int left  = arr[start]* arr[start];
		int right  =arr[end]* arr[end];
		
		if(left<right)
		{
			res[index--] =right;
			end--;
		}
		else 
		{
			res[index--]=left;
			start++;
		}
//		else
//		{
//			res[index--] =left;
//			start++;
//			end--;
//		}
	}
	return res;
}

//private static int[] sqrtOfSortedArray(int[] arr) {
//	// TODO Auto-generated method stub
//	int res []  =new int [arr.length];
//	for(int i=0;i<arr.length;i++)
//	{
//		res[i] =arr[i]*arr[i];
//	}
//	Arrays.sort(res);
//	return res;
//}


}
