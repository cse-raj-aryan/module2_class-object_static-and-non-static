class Employee{
	int id;
	String name;
	String mailId;
	long contactNo;
	Long adharNo;
	String panNo;
	String dateOfBirth;
	int age;
	String gender;
	String maritalStatus;
	static String company;
	static String branch;
	String department;
	static String reportingManager;
	String designation;
	long salary;
	String role;
	long uanNo;
	int yearOfExp;
	static String city;
	static String state;
	static String country;

	public void displayEmployeeDetail()
	{
		System.out.println("Employee Details");
		System.out.println("----------------");
		System.out.println("Employee Id: "+id);
		System.out.println("Name: "+name);
		System.out.println("MailId: "+mailId);
		System.out.println("Contact No: "+contactNo);
		System.out.println("AdharNo: "+adharNo);
		System.out.println("Pan No: "+panNo);
		System.out.println("DOB: "+dateOfBirth);
		System.out.println("Age: "+age);
		System.out.println("Gender: "+gender);
		System.out.println("Marital Status: "+maritalStatus);
		System.out.println("Company: "+company);
		System.out.println("Branch: "+branch);
		System.out.println("Department: "+department);
		System.out.println("Reporting Manager: "+reportingManager);
		System.out.println("Designation: "+designation);
		System.out.println("Salary: "+salary);
		System.out.println("Role: "+role);
		System.out.println("UAN No: "+uanNo);
		System.out.println("Year Of Experince: "+yearOfExp);
		System.out.println("City: "+city);
		System.out.println("State: "+state);
		System.out.println("Country: "+country);
		System.out.println();
	}

	public static void entry()
	{
	
		System.out.println("The Employee Entered the Office");
	}

	public static void login()
	{
		System.out.println("Employee logged in the System");
	}

	public static void shortBreak()
	{
		System.out.println("This is the time for a tea break.");
	}

	public static void task()
	{
		System.out.println("This is time do some work.");
	}

	public static void update()
	{
		System.out.println("Employee is updating his project.");
	}

	public static void meeting()
	{
		System.out.println("This is the time for meeting regarding the next project.");
	}

	public static void reversekt()
	{
		System.out.println("Knowledge");
	}


	public static void longBreak()
	{
		System.out.println("This is a time for a Lunch Break.");
	}

	public static void logout()
	{
		System.out.println("Employee logged out the system.");
	}

	public static void exit()
	{
		System.out.println("The employee exit the office.");
	}

}