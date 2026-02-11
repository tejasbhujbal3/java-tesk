class twodig_Nosum 
{
	public static void main(String[] args) 
	{
		int n = Integer.parseInt(args[0]);
		int digit = n%10;
		n=n/10;
		System.out.println("Two digit no sum is :"+(digit+n));
	}
}
