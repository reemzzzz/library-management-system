
package backend;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class AdminRole {
    private LibrarianUserDatabase database;  
    
    public AdminRole(){
        database = new LibrarianUserDatabase(constants.FileNames.LIBRARIANS_FILENAME);
        database.readFromFile();
    }
   public void addLibrarian(String librarianId, String name, String email,String address, String phoneNumber){
        LibrarianUser s = new LibrarianUser(librarianId, name, email, address , phoneNumber);
        database.insertRecord(s);
        //database.saveToFile();
   }
   public LibrarianUser[] getListOfLibrarians(){
       
       
        ArrayList<Interface> recordsArray=database.returnAllRecords();
        return recordsArray.toArray(new LibrarianUser[recordsArray.size()]);
       
      
   }
   public void removeLibrarian(String key){
       database.deleteRecord(key);
   }
   public void logout(){
       database.saveToFile();
   }
}

