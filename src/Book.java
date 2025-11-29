public class Book {
    private String isbn;
    private String title;
    private String author;
    private String genre;
    private int year;

    public Book(String isbn, String title, String author, String genre, int year){
        this.isbn = isbn;
        this.title =title;
        this.author=author;
        this.genre=genre;
        this.year=year;
    }

    public String getIsbn(){
        return isbn;
    }
    public String getTitle(){
        return title;
    }
    public String getAuthor(){
        return author;
    }
    public String getGenre(){
        return genre;
    }
    public int getYear(){
        return year;
    }

    @Override
    public String toString(){
        return "----------------------\n"+
                "ISBN: "+ isbn + "\n" +
                "Title: "+ title + "\n"+
                "Author: "+ author + "\n"+
                "Year: "+ year + "\n"+
                "----------------------";
    }
}
