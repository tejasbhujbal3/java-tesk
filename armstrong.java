class armstrong 
{
	public static void main(String[] args) 
	{
		int num = Integer.parseInt(args[0]);
		int temp = num;
		int sum = 0;
		int digit;
		while(num!=0)
		{
			digit = num%10;
			sum = sum + (digit*digit*digit);
			num = num/10;
		}
		if(temp == sum)
		{
		System.out.println("It is Armstrong no :"+temp);

		}
		else{
		System.out.println("It is not a Armstrong no :"+temp);

		}
	}
}
