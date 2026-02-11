class swapnowithoutusingvariable 
{
	public static void main(String[] args) 
	{
		int a = Integer.parseInt(args[0]);
		int b = Integer.parseInt(args[1]);
		System.out.println("A is"+a);
		System.out.println("B is"+b);

          a = a+b;
		  b = a-b;
		  a = a-b;
		System.out.println("A is"+a);
		System.out.println("B is"+b);

	}
}
