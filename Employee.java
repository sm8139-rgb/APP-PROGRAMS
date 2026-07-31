public class Employee {
    String name;
    int id;
    void display() {
        System.out.println("Name: " + name);
        System.out.println("id:" + id);
    }
    public static void main(String[] args) {
        Employee e1 = new Employee();
        Employee e2 = new Employee();
        e1.name = "ram";
        e1.id = 10;
        e2.name = "sai";
        e2.id = 10;
        e1.display();
        e2.display();
    }
} 
    
