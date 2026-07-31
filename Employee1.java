class Employee1
{
    String name;
    int id;
    void display()
    {
        System.out.println(name+" "+id);
    }
    public static void main(String args[])
    {
        Employee1 e1=new Employee1();
        Employee1 e2=new Employee1();
        e1.name="Ram";
        e1.id=1;
        e2.name="Sam";
        e2.id=2;
        e1.display();
        e2.display();
    }
}