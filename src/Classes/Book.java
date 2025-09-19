package Classes;


public class Book {
    private String book_id;
    private String book_title;
    private String book_author;
    private int book_stock;

    public Book(String book_id, String book_title, String book_author, int book_stock) {
        this.book_id = book_id;
        this.book_title = book_title;
        this.book_author = book_author;
        this.book_stock = book_stock;
    }

    public String getBook_id() {
        return book_id;
    }

    public void setBook_id(String book_id) {
        this.book_id = book_id;
    }

    public String getBook_title() {
        return book_title;
    }

    public void setBook_title(String book_title) {
        this.book_title = book_title;
    }

    public String getBook_author() {
        return book_author;
    }

    public void setBook_author(String book_author) {
        this.book_author = book_author;
    }

    public int getBook_stock() {
        return book_stock;
    }

    public void setBook_stock(int book_stock) {
        this.book_stock = book_stock;
    }

    @Override
    public String toString() {
        
        return "Id: " + book_id + "- Title: " + book_title + "- Author: " + book_author+"- Stock: "+book_stock;
    }

    public void remove_sock(){
        if (book_stock>0) {
            book_stock--;
        }
    }
}




