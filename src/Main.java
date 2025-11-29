import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input= new Scanner(System.in);
        BookManager manager= new BookManager();

        //load json as startup
        manager.loadBooksFromJson();

        while (true){
            System.out.println("**** Book Management System ****");
            System.out.println("1- Add Book");
            System.out.println("2- List Books");
            System.out.println("3- Remove Book");
            System.out.println("4- Find Book by ISBN");
            System.out.println("5- Find Book by Author");
            System.out.println("6- Total Books");
            System.out.println("0- Exit");
            System.out.println("Please select the action you would like to take: ");

           int choice=Integer.parseInt(input.nextLine());

           if (choice==0){
               manager.saveBooksToJson();
               System.out.println("Exiting... Goodbye!");
               break;
           }

            switch (choice){
                case 1://add book
                    System.out.println("Enter the ISBN number");
                    String isbn= input.nextLine();

                    System.out.println("Enter the title");
                    String title= input.nextLine();

                    System.out.println("Enter the author");
                    String author= input.nextLine();

                    System.out.println("Enter the genre");
                    String genre= input.nextLine();

                    System.out.println("Enter the year of publication");
                    int year= input.nextInt();
                    input.nextLine();

                    //book object
                    Book b= new Book(isbn,title,author, genre, year);
                    manager.addBook(b);
                    break;

                case 2://list books
                    manager.listBooks();
                    break;

                case 3://remove book
                    System.out.println("Enter the ISBN of the book you want to remove: ");
                    String removeIsbn= input.nextLine();
                    manager.removeBook(removeIsbn);
                    break;

                case 4://find book by isbn
                    System.out.println("Please enter the ISBN of the book you want to find: ");
                    String Isbn = input.nextLine();
                    Book foundBook = manager.findByIsbn(Isbn);

                    if (Isbn ==null){
                        System.out.println("Book is not found.");
                        return;
                    }else {
                        System.out.println(foundBook);
                    }
                    break;

                case 5://find book by author
                    System.out.println("Please enter the author name: ");
                    String Author = input.nextLine();
                    ArrayList<Book> results = manager.findByAuthor(Author);

                    if (results.isEmpty()){
                        System.out.println("No books found for this author.");
                    }else {
                        for (Book B: results){
                            System.out.println(B);
                        }
                    }
                    break;

                case 6://exit
                    return;

                default:
                    System.out.println("Invalid choice!");

            }
        }
    }
}






















