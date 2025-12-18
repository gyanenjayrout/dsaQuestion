package Recurssion;
//x ^n  = x* x^(n-1)
public class XpowN_On_height {

	public static void main(String[] args) {
		
		int x =2;
		int n =3;
		
		int result = power(x, n);
		
		System.out.println(result);
	}

	private static int power(int x, int n) {
		// TODO Auto-generated method stub
		if(n==0)
		{
			return 1;
		}
		if(x==0)
		{
			return 0;
		}
		
		int xpownm1 = power(x, n-1);
		//The recursive case divides the problem into smaller parts until the base case is reached
		int result = x* xpownm1;
		
		
		
		return result;
	}
}
