class  dominos_bill
{
	public static void main(String[] args) 
	{
		float priserolls = 60;
		float prisepuffs = 25;
		int rolls = 4;
		int puffs = 3;
		float a = priserolls*rolls;
		float b = prisepuffs*puffs;
		float c = 50;

		System.out.println("                  Dominos             ");
		System.out.println("--------------------------------------");
		System.out.println(" Name             Quantity       Prise");
		System.out.println("Chicken Rolls  :     "+rolls+"           "+a);
		System.out.println("Vegetable Puff :     "+puffs+"           "+b);
		System.out.println("--------------------------------------");
		System.out.println("Total Befor discount:            "+(a+b));
		System.out.println("Discount            :            -"+c);
		System.out.println("--------------------------------------");
		System.out.println("Total          :                 "+(a+b-c));
		System.out.println("--------------------------------------");



	}
}
