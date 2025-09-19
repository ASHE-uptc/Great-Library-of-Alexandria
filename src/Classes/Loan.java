package Classes;
import Classes.User;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
public class Loan {
    User loan_user=new User(null, null);
    private LocalDate loan_date;
    private LocalDate return_date=loan_date.plusDays(8);

    public Loan(User loan_user, LocalDate loan_date, LocalDate return_date) {
        this.loan_user = loan_user;
        this.loan_date = loan_date;
        this.return_date = return_date;
    }

    public User getLoan_user() {
        return loan_user;
    }

    public void setLoan_user(User loan_user) {
        this.loan_user = loan_user;
    }


    public void setLoan_user_name(String loan_user_name) {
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
        return "User= " + loan_user + ", Loan Date= " + loan_date + ", Return Date= " + return_date + "]";
    }


    


    

}
