import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import Classes.Book;
import Classes.BooksLoader;
import Classes.Loan;
import Classes.User;


public class Main {
    
    public static void main(String[] args) throws Exception {
        boolean exit=false;
        Scanner ent=new Scanner(System.in);

        List<Book> bookList=BooksLoader.LoadBooks("src/bookList.txt");
        List<Loan> loans = new ArrayList<>();
       
        

        while (exit!=true) {
            
            
            System.out.println("Welcome to the Great Library of Alexandria!---------------------------- \n"+ 
            "Choose an option:\n"+
            "1) See available books.\n"+
            "2) Select a book to borrow.\n"+
            "3) Show loans made.\n"+
            "----------------------------------------------------------------------");
            short optn=ent.nextShort();
           
    
        
            switch (optn) {
                    case 1:

                        System.out.println("Book Catalog B=B=B=B=B=B=B=B=B=B=B=B=B=B=B=B=B=B=B=B=B");
                        System.out.println("This is our books catalog:");    

                        for (Book b : bookList) {
                            System.out.println(b);
                        }

                        System.out.println("-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+\n"+
                        "Enter 0 to back");

                        short op=ent.nextShort();

                        if (op==0) {
                            break;
                        }

                    case 2:
                    List<Book> loan_bookList = new ArrayList<>();
                        //Ask Book id
                        System.out.println("To borrow a book, please enter the id of that book or enter 0 to back.");
                        short id_selected=ent.nextShort();

                        if (id_selected==0) { //0 to back to menu
                            break;
                        }

                        if (id_selected>bookList.size()) { //Try again the id
                            do {
                                System.out.println("Can not found that id, try again.");
                                id_selected=ent.nextShort();
                            } while (id_selected>bookList.size());
                        }
                        
                        Book selected_book=bookList.get(id_selected-1); //Book selected .get(index-1)

                        if (selected_book.getBook_stock() > 0) { //If Book stock >0, remove 1 unit 
                            selected_book.remove_sock();
                            loan_bookList.add(selected_book); //Replaces for book selected
                            System.out.println("\nYou borrowed: " + selected_book.getBook_title());
                        } else {
                            System.out.println("No stock available for: " + selected_book.getBook_title());
                        }
                        
                        if (!loan_bookList.isEmpty()) {
                        ent.nextLine(); // limpiar buffer
                        System.out.println("\nEnter your user data to continue:");
                        System.out.print("Name: ");
                        String user_name = ent.nextLine();

                        System.out.print("ID: ");
                        String user_id = ent.nextLine();
                        System.out.print("\n");
                        User user = new User(user_name, user_id);
                        LocalDate loan_date = LocalDate.now();
                        LocalDate return_date=LocalDate.now().plusDays(8);

                        Loan loan = new Loan(user, loan_bookList, loan_date, return_date);
                        loans.add(loan);

                        System.out.println("Loan completed for user " + user.getUser_name()+".\n");
                        }
                        break;
                    case 3:
                        if (loans.isEmpty()) {
                            System.out.println("You didn't make any loan yet.");
                        }
                        else{
                            int counter=1;
                            System.out.println("History of Loans ||||||||||||||||||||||||||||||||||||||||||||||||||||");
                            
                                    for (Loan l : loans) {
                                    System.out.println("Loan No. "+(counter++)+"__________________________________"+"\n"+l);
                                    }
                            
                            System.out.println("-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+\n"+
                        "Enter 0 to back");

                        short op3=ent.nextShort();

                        if (op3==0) {
                            break;
                        }
                    }
            }
        }  
    }
}

