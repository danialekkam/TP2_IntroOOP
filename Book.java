 public class Book {


 private String title;
 private String author;
 private double price;
private int year;

 public String getTitle() { return title; }
 public String getAuthor() { return author; }
 public double getPrice() { return price; }
public int getYear() {return year;}

 public void setTitle(String title) { this.title = title; }
 public void setAuthor(String author) { this.author = author; }
 public void setPrice(double price) { this.price = price; }
public void setYear(int year) {this.year=year;}

 public void displayInfo() {
 System.out.println("Title : " + title);
 System.out.println("Author : " + author);
 System.out.println("Price : " + price + " DA");
 System.out.println("year : "+ year);
 System.out.println("---------------------------");
 }
 } 

