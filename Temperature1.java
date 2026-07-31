class Temperature1
{
    float c,f;
    void convert()
    {
        f=(c*9/5)+32;
        System.out.println("Celsius: "+c);
        System.out.println("Fahrenheit: "+f);
    }
    public static void main(String args[])
    {
        Temperature1 t=new Temperature1();
        t.c=30;
        t.convert();
    }
}