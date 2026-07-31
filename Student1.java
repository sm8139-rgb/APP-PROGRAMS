class Student1 {
    String name;
    int age;
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
    public static void main(String[] args) {
        Student1 s1 = new Student1();
        Student1 s2 = new Student1();
        s1.name = "sai";
        s1.age = 19;
        s2.name = "satya";
        s2.age = 20;
        s1.display();
        System.out.println();
        s2.display();
    }
}