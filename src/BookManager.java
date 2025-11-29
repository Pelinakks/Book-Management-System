
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;

public class BookManager {
    ArrayList<Book> books= new ArrayList<>();
    private Gson gson=new Gson();

    public void addBook(Book book){
        if (isbnExist(book.getIsbn())){
            System.out.println("You already have this book in the system!");
            return;
        }
        books.add(book);
        System.out.println("You added a new book into the system successfully!");
    }

    public void listBooks(){
        if (books.isEmpty()){
            System.out.println("There are no books in the system!");
            return;
        }
        for (Book b: books){
            System.out.println(b);
        }
    }

    public void removeBook(String isbn){
        Book b= findByIsbn(isbn);
        if (b== null){
            System.out.println("Book not found.");
            return;
        }
        books.remove(b);
        System.out.println("Book removed successfully!");
    }

    public ArrayList<Book> findByAuthor(String author){
        ArrayList<Book> results= new ArrayList<>();
        for (Book b: books){
            if (b.getAuthor().equals(author)){
                results.add(b);
            }
        }
        return results;
    }

    public Book findByIsbn(String isbn){
        for (Book b : books){
            if (b.getIsbn().equals(isbn)){
                return b;
            }
        }
        return null;
    }

    public boolean isbnExist(String isbn){
        for (Book b: books){
            if (b.getIsbn().equals(isbn))
                return true;
        }
        return false;
    }

    public void saveBooksToJson(){
        try {
            FileWriter writer = new FileWriter("books.json");
            gson.toJson(books, writer);
            writer.close();
            System.out.println("Books saved to JSON file.");

        } catch (IOException e) {
            System.out.println("Error saving JSON file: " + e.getMessage());
        }
    }
    public void loadBooksFromJson() {
        try {
            FileReader reader = new FileReader("books.json");

            Type type = new TypeToken<ArrayList<Book>>() {}.getType();
            books = gson.fromJson(reader, type);

            if (books == null)
                books = new ArrayList<>();

            reader.close();
            System.out.println("Books loaded from JSON file.");

        } catch (IOException e) {
            System.out.println("No JSON file found. Starting with empty list.");
        }
    }

}
