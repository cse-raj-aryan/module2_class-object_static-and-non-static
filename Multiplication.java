import java.util.Scanner;
class Multiplication{
	public static void main(String args[])
	{
		Scanner obj=new Scanner(System.in);
		int n;
		System.out.println("Enter any number: ");
		n=obj.nextInt();

		System.out.println("Table of "+n+" is: ");
		for(int i=1;i<=10;i++)
		{
			System.out.println(n+" * "+i+" is: "+n*i);
		}
	}
}