package Classes;
import Classes.User;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
import Classes.Book;

public class Loan {
    private User user;
    private List<Book> loan_Listbooks;
    private LocalDate loan_date=LocalDate.now();
    private LocalDate return_date;

    public Loan(User user, List<Book> loan_Listbooks, LocalDate loan_date, LocalDate return_date) {
        this.user = user;
        this.loan_Listbooks = loan_Listbooks;
        this.loan_date = loan_date;
        this.return_date = return_date;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<Book> getLoan_Listbooks() {
        return loan_Listbooks;
    }

    public void setLoan_Listbooks(List<Book> loan_Listbooks) {
        this.loan_Listbooks = loan_Listbooks;
    }

    public LocalDate getLoan_date() {
        return loan_date;
    }

    public void setLoan_date(LocalDate loan_date) {
        this.loan_date = loan_date;
    }

    public LocalDate getReturn_date() {
        return return_date;
    }

    public void setReturn_date(LocalDate return_date) {
        this.return_date = return_date;
    }

    @Override
    public String toString() {
        return "User=" + user + "\nBooks=" + loan_Listbooks + "\nLoan Date= " + loan_date
                + "\nReturn Date= " + return_date+"\n";
    }

    

    
    


    

    

   
    
    
    


}
    


    

