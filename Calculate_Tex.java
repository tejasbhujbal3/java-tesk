class Calculate_Tex 
{
	public static void main(String[] args) 
	{
		double amount = Double.parseDouble(args[0]);
		double tax = amount*4.9/100;
		System.out.println("Tax is :"+tax);
	}
}
