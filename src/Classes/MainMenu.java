package Classes;

import java.util.*;
import Classes.Loan;
import java.time.LocalDate;

public class MainMenu {
    boolean exit=false;

    public void showMainMenu(){

    while (exit!=true) {
            Scanner ent=new Scanner(System.in);
            List<Book> bookList=BooksLoader.LoadBooks("src/bookList.txt");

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
                System.out.println("To make a loan you must enter the Following user data: \n");
                System.out.println("User name: "); ent.nextLine();
                
                String user_name=ent.nextLine(); 
                System.out.println("User id: "); 
                String user_id=ent.nextLine();
                User user_borrow=new User(user_name, user_id);
                
                   Loan book_loan=new Loan(user_borrow, LocalDate.now(), LocalDate.now().plusDays(8));

                   short stayer=1;
                do {
                    System.out.println("To borrow a book, please enter the id of that book or enter 0 to back.");
                    short id_selected=ent.nextShort();

                    if (id_selected==0) {
                        break;
                    }

                    if (id_selected>bookList.size()) {
                        do {
                            System.out.println("Can not found that id, try again.");
                            id_selected=ent.nextShort();
                        } while (id_selected>bookList.size());
                    }

                    System.out.println("You have succesfully borrowed:\n"+

                    book_loan.toString()+
                    


                    "\nDo you want to borrow another book?: "+
                    "1) Yes\n"+
                    "2) Back to menu\n");

                    short op2=ent.nextShort();

                    if (op2==2) {
                        break;
                    }
                } while (stayer!=0);

                case 3:
                    
                    break;
            
                default:
                    break;
            }
    }   }
}
