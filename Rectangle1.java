class Rectangle1
{
    int length;
    int breadth;
    void area()
    {
        System.out.println("Area: "+(length*breadth));
    }
    public static void main(String args[])
    {
        Rectangle1 r=new Rectangle1();
        r.length=10;
        r.breadth=5;
        r.area();
    }
}