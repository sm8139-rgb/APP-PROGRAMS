class Marks1
{
    int m1,m2,m3;
    void result()
    {
        int total=m1+m2+m3;
        int avg=total/3;
        System.out.println("Total: "+total);
        System.out.println("Average: "+avg);
    }
    public static void main(String args[])
    {
        Marks1 m=new Marks1();
        m.m1=80;
        m.m2=75;
        m.m3=90;
        m.result();
    }
}