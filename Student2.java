class Student2
{
    String name;
    int roll;

    void display()
    {
        System.out.println("Name: "+name);
        System.out.println("Roll: "+roll);
    }

    public static void main(String args[])
    {
        Student2 s=new Student2();
        s.name="Aman";
        s.roll=102;
        s.display();
    }
}