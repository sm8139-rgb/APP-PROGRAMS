class Student {
    String name;
    int roll_no;
    String department;

    public static void main(String[] args) {
        Student s = new Student();
        s.name = "Pranav";
        s.roll_no = 61;
        s.department = "CSE";
        System.out.println("Name: " + s.name);
        System.out.println("roll no: " + s.roll_no);
        System.out.println("department: " + s.department);
    }
}