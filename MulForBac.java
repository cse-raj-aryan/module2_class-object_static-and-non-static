class MulForBac{
	public static void multi(int s,int e)
	{
			if(s<e)
			{
				for(int i=s;i<=e;i++)
				{
					if(i%2==0){
					for(int j=1;j<=10;j++)
					{
						System.out.print(i*j+" ");
					}
					System.out.println();
				}
				}
			}

			else if(s>e)
			{
				for(int i=s;i>=e;i--)

				{
					if(i%2!=0){
					for(int j=10;j>=1;j--)
					{
						System.out.print(i*j+" ");
					}
					System.out.println();
				}
				}
			}
			else{
				System.out.println("Invalid choice");
			}
	}
}