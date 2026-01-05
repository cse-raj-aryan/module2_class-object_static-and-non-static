class Mathematical{

	public void square(int n)
	{
		int sq=n*n;
		System.out.println("Square of the number is: "+sq);
	}


	public void cube(int n)
	{
		int cu=n*n*n;
		System.out.println("Cube of the number is: "+cu);
	}


	public void squareroot(int n) {
    int root = 0;
    for (int i = 1; i * i <= n; i++) {
        if (i * i == n) {
            root = i;
            break;
        }
    }
    System.out.println("Square root of the number is: " + root);
}



	public void cuberoot(int n) {
    int root = 0;
    for (int i = 1; i * i * i <= n; i++) {
        if (i * i * i == n) {
            root = i;
            break;
        }
    }
    System.out.println("Cube root of the number is: " + root);
}

}