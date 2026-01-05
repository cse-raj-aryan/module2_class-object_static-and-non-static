class Students{

    int id;
    String name;
    long contactNumber;

    public void create() {
        System.out.println("Student Created.");
    }

    public void insert() {
        System.out.println("Data Inserted Successfully.");
    }

    public void read() {
        System.out.println("Student Details:");
        System.out.println("Id: " + id);
        System.out.println("Name: " + name);
        System.out.println("Contact No: " + contactNumber);
    }

    public void update() {
        System.out.println("The student data updated successfully.");
    }

    public void delete() {
        System.out.println("The student data deleted successfully.");
    }

    public void exit() {
        System.out.println("Thank you! Visit Again!");
    }
}