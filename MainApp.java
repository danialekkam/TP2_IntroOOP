  public class MainApp {
 public static void main(String[] args) {
 Book book1 = new Book();
 book1.setTitle("Clean Code");
 book1.setAuthor("Robert C. Martin");
 book1.setPrice(3200.0);
 book1.setYear(2007);
 
  Book book2 = new Book();
 book2.setTitle("Effective Java");
 book2.setAuthor("Joshua Bloch");
 book2.setPrice(4500.0);
 
  //book1.title = "Hacked!";
Book book3=new Book();
book3.setTitle("analyse");
book3.setAuthor("dania");
book3.setPrice(1000.0);
book3.setYear(2009);

book2.setTitle("Effective Java");
book2.setAuthor("Joshua Bloch");
book2.setPrice(3999.0);
book2.setYear(2010);

System.out.println("=== Book 1 ===");
book1.displayInfo();
System.out.println("=== Book 2 ===");
book2.displayInfo();
System.out.println("====Book3===");
book3.displayInfo();
System.out.println("Book 1 price is: " + book1.getPrice() + " DA");
book1.setPrice(2900.0);
System.out.println("=== Book 1 after price update ===");
book1.displayInfo();
System.out.println("Book3 year is: " +book3.getPrice() + "DA");
book3.displayInfo();
System.out.println("=== Book 2 after price update ===");
book2.setTitle("Effective Java");
book2.setAuthor("Joshua Bloch");
book2.setPrice( 3999.0);
book2.setYear(2009);
book2.displayInfo();




book1.displayInfo();
 }
  } 
  
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 