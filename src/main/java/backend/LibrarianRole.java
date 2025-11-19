
package backend;



import java.time.LocalDate;
import java.util.ArrayList;
import static
        java.time.temporal.ChronoUnit.DAYS;

public class LibrarianRole {
    private BookDatabase booksDatabase;
    private StudentBookDatabase sBDatabase ;

    public LibrarianRole() {
        booksDatabase = new BookDatabase(constants.FileNames.BOOKS_FILENAME);
        sBDatabase = new StudentBookDatabase(constants.FileNames.STUDENTSBOOKS_FILENAME);
        booksDatabase.readFromFile();
        sBDatabase.readFromFile();
    }
    
    public void addBook(String id,String title,String authorName,String publisherName,int quantity){
        Book b = new Book( id, title, authorName,  publisherName, quantity);
        booksDatabase.insertRecord(b);
        //booksDatabase.saveToFile();
    }
    public Book[] getListOfBooks(){
       
        ArrayList<Interface> recordsArray=booksDatabase.returnAllRecords();
        return recordsArray.toArray(new Book[recordsArray.size()]);
        //return booksDatabase.returnAllRecords().toArray(new Book[0]);
    }
    public StudentBook[] getListOfBorrowingOperations(){
        ArrayList<Interface> recordsArray=sBDatabase.returnAllRecords();
        return recordsArray.toArray(new StudentBook[recordsArray.size()]);
        //return booksDatabase.returnAllRecords().toArray(new StudentBook[0]);
        }
    
    public int borrowBook(String studentId,String bookId,LocalDate borrowDate){
        Book b = (Book) booksDatabase.getRecord(bookId);
        
        if((sBDatabase.contains(studentId + "," + bookId))){
               return 1;
         }
        
        else if (b.getQuantity() == 0){
           return 0;
       }
                 
       else {
           b.setQuantity(b.getQuantity()-1);
           StudentBook sb = (StudentBook) sBDatabase.createRecordFrom(studentId + "," + bookId + "," + borrowDate);
           sBDatabase.insertRecord(sb);
           //sBDatabase.saveToFile();
           return 2;
       }

           
    }
    
    public double returnBook(String studentId,String bookId,LocalDate returnDate){
           StudentBook sb = (StudentBook)sBDatabase.getRecord(studentId+","+bookId);
           Book b = (Book)booksDatabase.getRecord(bookId);
           
               b.setQuantity(b.getQuantity()+1);
               long daysBetween = DAYS.between(sb.getBorrowDate(),returnDate);
               sBDatabase.deleteRecord(studentId + "," + bookId);
               //sBDatabase.saveToFile();
               
               if(daysBetween <= 7) {
                   return 0;
               }
               return ((daysBetween-7)*0.5);
    }
    
       public void logout(){
           if(getListOfBorrowingOperations().length == 0)
              booksDatabase.saveToFile();
           else
           {
            sBDatabase.saveToFile();
            booksDatabase.saveToFile();
       
           }
       
   }
    
 
    
}
