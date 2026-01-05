class Client{
	String name;
	String address;
	long contactNumber;
	int pincode;
	String city;
	String state;
	static String country;
	static String visitedto;
	static String companycode;


	Client(String name, String address, long contactNumber, int pincode, String  city, String state)
	{
		this.name=name;
		this.address=address;
		this.contactNumber=contactNumber;
		this.pincode=pincode;
		this.city=city;
		this.state=state;
	}


	static{
		country="India";
		visitedto="Capgemini";
		companycode="CG0824";
	}


	public void display()
	{
		System.out.println("\nClient Details: ");
		System.out.println("----------------");
		System.out.println("Client Name: "+name);
		System.out.println("Address: "+address);
		System.out.println("Contact no: "+contactNumber);
		System.out.println("Pincode: "+pincode);
		System.out.println("City: "+city);
		System.out.println("State: "+state);
		System.out.println("Country: "+country);
		System.out.println("Visited to: "+visitedto);
		System.out.println("companycode: "+companycode);
	}


}