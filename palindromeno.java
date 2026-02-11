class  palindromeno
{
	public static void main(String[] args) 
	{
		int n = Integer.parseInt(args[0]);
		int t=n;
		int r=0;
		while(n!=0){
		 int digit=n%10;
			r = r*10+digit;
			n=n/10;
		}
		if(r==t)
		{
		System.out.println("It is Palindrome :"+t);
		}
		else
		{
		System.out.println("It is Not a Palindrome :"+t);

		}
	}
}
