
package backend;
import java.time.LocalDate;

public class StudentBook implements Interface {
    private String studentId;
    private String bookId;
    private LocalDate borrowDate ; //ask

    public StudentBook(String studentId, String bookId, LocalDate borrowDate) {
        this.studentId = studentId;
        this.bookId = bookId;
        this.borrowDate = borrowDate;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getBookId() {
        return bookId;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    
 
    @Override
      public String getSearchKey(){
       String x = this.studentId + "," +this.bookId;
       return x;
    }

    @Override
    public String lineRepresentation() {
        String x=this.studentId+","+this.bookId + "," + this.borrowDate;
        return x;
    }


}
    


