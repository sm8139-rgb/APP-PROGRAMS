class Book1
{
    String title;
    String author;
    int price;
    public static void main(String args[])
    {
        Book1 b=new Book1();
        b.title="Java";
        b.author="James";
        b.price=500;
        System.out.println("Title: "+b.title);
        System.out.println("Author: "+b.author);
        System.out.println("Price: "+b.price);
    }
}