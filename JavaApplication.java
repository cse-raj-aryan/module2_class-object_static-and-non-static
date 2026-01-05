import java.util.Scanner;
class JavaApplication{
	//public static Students s;
	public static void execution()
	{
		// Student.city="Jalandhar";
		// Student.state="Punjab";
		// Student.country="India";

		// Student s1=new Student();
		// System.out.println("Adress at which s1 data is stored: "+s1);            //for student
		// s1.id=1;
		// s1.name="Aryan";
		// s1.mailId="aryan08162@gmail.comn";
		// s1.contactNumber=8092516943l;
		// s1.display();


		// Student s2=new Student();
		// System.out.println("Adress at which s2 data is stored: "+s2);
		// s2.id=2;
		// s2.name="Raj";
		// s2.mailId="raj08@gmail.comn";
		// s2.contactNumber=8092516943l;
		// s2.display();


		// Employee.company="Capgemini";
		// Employee.reportingManager="Mr.Rahul Gupta";
		// Employee.city="Phagwara";
		// Employee.state="Punjab";
		// Employee.country="India";
		// Employee.branch="Computer Science";

		// Employee e1=new Employee();
		// e1.id=1;
		// e1.name="Aryan";
		// e1.mailId="aryan08162@gmail.com";
		// e1.contactNo=8092516943l;
		// e1.adharNo=217828728727l;
		// e1.panNo="B1323U38";
		// e1.dateOfBirth="08/04/2005";
		// e1.age=20;
		// e1.gender="Male";
		// e1.maritalStatus="Single";
		// e1.department="Testing & Methodlogy";
		// e1.designation="Software Engineer";
		// e1.salary=70000;
		// e1.role="Frontend Developer";
		// e1.uanNo=783191733717388323l;
		// e1.yearOfExp=6;
		// e1.displayEmployeeDetail();



		// Employee e2=new Employee();
		// e2.id=2;
		// e2.name="Raj";
		// e2.mailId="raj162@gmail.com";
		// e2.contactNo=8092516943l;
		// e2.adharNo=213673838727l;
		// e2.panNo="B7989U30";
		// e2.dateOfBirth="10/12/2005";
		// e2.age=22;
		// e2.gender="Male";
		// e2.maritalStatus="Married";
		// e2.department="Web-Development";
		// e2.designation="Software Engineer";
		// e2.salary=100000;
		// e2.role="Frontend Developer";
		// e2.uanNo=783191733717388323l;
		// e2.yearOfExp=8;
		// e2.displayEmployeeDetail();



		// Employee e3=new Employee();
		// e3.id=3;
		// e3.name="Sanket";
		// e3.mailId="sanket783@gmail.com";
		// e3.contactNo=812382788l;
		// e3.adharNo=2178267372727l;
		// e3.panNo="B1323U38";
		// e3.dateOfBirth="22/09/2004";
		// e3.age=20;
		// e3.gender="Male";
		// e3.maritalStatus="Single";
		// e3.department="Testing & Methodlogy";
		// e3.designation="Software Engineer";
		// e3.salary=50000;
		// e3.role="Frontend Developer";
		// e3.uanNo=783191733717388323l;
		// e3.yearOfExp=3;
		// e3.displayEmployeeDetail();


		// Employee e4=new Employee();
		// e4.id=4;
		// e4.name="Shreya";
		// e4.mailId="shreya637@gmail.com";
		// e4.contactNo=6123827828l;
		// e4.adharNo=2637837389389l;
		// e4.panNo="B1323U38";
		// e4.dateOfBirth="02/02/2002";                   //for employee based problem
		// e4.age=22;
		// e4.gender="Female";
		// e4.maritalStatus="Single";
		// e4.department="Testing & Methodlogy";
		// e4.designation="Software Engineer";
		// e4.salary=55000;
		// e4.role="Frontend Developer";
		// e4.uanNo=783191733717388323l;
		// e4.yearOfExp=4;
		// e4.displayEmployeeDetail();


		// System.out.println("Stages through which an employee goes..");
	    // System.out.println("---------------------------------------");

		// Employee.entry();
		// Employee.login();
		// Employee.task();
		// Employee.shortBreak();
		// Employee.update();
		// Employee.meeting();
		// Employee.reversekt();
		// Employee.longBreak();
		// Employee.logout();
		// Employee.exit();






		// System.out.println(Members.sv);
		// Members.sm();

		// Members m=new Members();              //for Initializer--- static and non static variable,methods and blocks.
		// System.out.println(m.nsv);
		// m.nsm();







		// Scanner obj = new Scanner(System.in);
        // boolean condition = true;

        // do {
        //     System.out.println("elect your choice:");
        //     System.out.println("-------------------");
        //     System.out.println("1. Create Student");
        //     System.out.println("2. Insert Student Data");
        //     System.out.println("3. Read Student Data");
        //     System.out.println("4. Update Student Data");
        //     System.out.println("5. Delete Student Data");
        //     System.out.println("6. Exit");

        //     int ch = obj.nextInt();

        //     switch (ch) {

        //         case 1:
        //             s = new Students();
        //             s.create();
        //             break;

        //         case 2:
        //             if (s == null) {
        //                 System.out.println("Please create student first!");
        //                 break;
        //             }
                    
        //             System.out.print("Enter ID: ");
        //             s.id = obj.nextInt();
        //             obj.nextLine(); 

        //             System.out.print("Enter Name: ");
        //             s.name = obj.nextLine();

        //             System.out.print("Enter Contact Number: ");            for switch case Q(stundent based problem)
        //             s.contactNumber = obj.nextLong();

        //             s.insert();
        //             break;

        //         case 3:
        //             if (s == null) {
        //                 System.out.println("No student data available!");
        //                 break;
        //             }
        //             s.read();
        //             break;

        //         case 4:
        //             if (s == null) {
        //                 System.out.println("No student to update!");
        //                 break;
        //             }
        //             System.out.println("Enter the updated Contact Number: ");
        //             s.contactNumber = obj.nextLong();
        //             s.update();
        //             break;

        //         case 5:
        //             if (s == null) {
        //                 System.out.println("No student to delete!");
        //                 break;
        //             }
        //             s.delete();
        //             s = null;
        //             break;

        //         case 6:
        //             condition = false;
        //             if (s != null) {
        //                 s.exit();
        //             } else {
        //                 System.out.println("Thank you! Visit Again!");
        //             }
        //             break;

        //         default:
        //             System.out.println("Invalid choice! Try again.");
        //     }

        // } while (condition);

        // obj.close();





     // for multiplication table of forward even backward odd no
		// Scanner obj=new Scanner(System.in);
		// System.out.println("Enter a starting point: ");
		// int s=obj.nextInt();
		// System.out.println("Enter the ending point: ");
		// int e=obj.nextInt();
		// MulForBac.multi(s,e);





		// Stu s1=new Stu();            no argument constructor
		// Stu s2=new Stu();





		// ParaCons  s1=new ParaCons(1,"Aryan","aryan08162@gmail.com",8092516943l);
		// s1.display();
		// 																				//parametrized constructor
		// ParaCons s2=new ParaCons(2,"Raj","raj27@gmail.com", 738832839l);
		// s2.display();





		//parameterized constructor 2nd example based on client 


		// Client c1=new Client("Aryan","Dumraon",8092516943l,802119,"Buxar","Bihar");
		// c1.display();

		// Client c2=new Client("Raj","Mujaffarpur",38217387220l,738299,"Madhuabni","Bihar");
		// c2.display();


		// Client c3=new Client("Shambhu","Bihiya",7387628788l,802119,"Bhojpur","Jharkhand");
		// c3.display();






		// Mathematical m=new Mathematical();
		// Scanner obj=new Scanner(System.in);
		// System.out.println("Enter a number: ");    
		// int a=obj.nextInt();

		// m.square(a);
		// m.cube(a);
		// m.squareroot(a);
		// m.cuberoot(a);











	}
}