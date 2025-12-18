package Recurssion;
//The Fibonacci sequence, also known as Fibonacci numbers, is defined as
//the sequence of numbers in which each number in the sequence is equal to the sum of two numbers before it.
public class FibonacciSerais {
	
	public static void main(String[] args) {
		int a =0;
		int b =1;
		System.out.println(0);
		System.out.println(1);
		
		int n = 7;
		 calculateF(a, b, n-2);
		
	}

	private static void calculateF(int a, int b, int n) {
		// TODO Auto-generated method stub
		
		if(n==0)
		{
			return;
		}
			
		
		int c  =a +b;
		System.out.println(c);
		
		calculateF(b, c,n-1);
		
	}

}
