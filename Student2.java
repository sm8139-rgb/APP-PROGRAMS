class Student2 {
    String name;
    int rollNo;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
    }

    public static void main(String[] args) {
        Student2 s = new Student2();
        s.name = "Pranav";
        s.rollNo = 101;
        s.display();
    }
}