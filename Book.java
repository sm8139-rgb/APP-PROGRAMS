public class Book
{
    String author;
    float price;
    String title;
    public static void main(String[] args)
    {
        Book b = new Book();
        b.title = "Java";
        b.author = "Nolan";
        b.price = 500;
        System.out.println("Title: " + b.title);
        System.out.println("Author: " + b.author);
        System.out.println("Price: " + b.price);
    }
}