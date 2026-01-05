class ParaCons{
	int id;
	String name;
	String mailId;                //Global Variable
	long contactNumber;


	ParaCons(int id, String name, String mailId, long contactNumber)    //Constructor with local variable
	{
		this.id=id;
		this.name=name;
		this.mailId=mailId;                            // used this keyword to initialize the non static variable
		this.contactNumber=contactNumber;
	}

	static String city;
	static String state;
	static String country;

	static{
		city="Phagwara";
		state="Punjab";             // Assigning value to the static variables
		country="India";
	}

	public void display()
	{
		System.out.println("Student detals: ");
		System.out.println("----------------");
		System.out.println("Id: "+id);
		System.out.println("Name: "+name);
		System.out.println("MailId: "+mailId);
		System.out.println("Contact no: "+contactNumber);                   //display method to print all the data 
		System.out.println("City: "+city);
		System.out.println("State: "+state);
		System.out.println("Country: "+country);
	}


}