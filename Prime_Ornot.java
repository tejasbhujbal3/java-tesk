class Prime_Ornot
{
	public static void main(String[] args) 
	{
		
		int n = Integer.parseInt(args[0]);
		int isprime=1;
		for(int i=2;i<n;i++)
		{
			isprime = 1;
			if(n%i==0)
				{
					isprime++;
					break;
				}
		}
		if(isprime==1)
			{
			 System.out.println(n+" is Prime");
			}
			else
				{
					System.out.println(n+" is Not Prime");

				}
	}
}
