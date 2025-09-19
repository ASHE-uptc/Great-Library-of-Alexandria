package Classes;

import java.io.*;
import java.util.*;
import java.time.LocalDate;

public class BooksLoader {
    public static List<Book> LoadBooks(String pathFile){
        List<Book> books=new ArrayList<>();

        try (BufferedReader buffer_reader=new BufferedReader(new FileReader("src/bookList.txt"))){
            String line;
            while ((line=buffer_reader.readLine())!=null) {

                String [] values=line.split(",");
                
                String id=values[0];
                String title=values[1];
                String author=values[2];
                int stock=Integer.parseInt(values[3]);

                books.add(new Book(id, title, author, stock));
            }
        }
         catch (Exception e) {
            System.out.println("Error loading the file.");
        }
        return books;
    }
}
