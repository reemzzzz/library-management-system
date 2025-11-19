
package backend;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.PrintWriter;

public class LibrarianUserDatabase extends database {

    public LibrarianUserDatabase(String filename) {
        super(filename);
    }
   

    public void readFromFile(){
            try{
            File file = new File(getFilename());
            Scanner sc = new Scanner(file);
            while(sc.hasNextLine()){
                String line = sc.nextLine();
                String [] lb = line.split(",");
                Interface u = new LibrarianUser(lb[0],lb[1],lb[2],lb[3],lb[4]);
               //System.out.println(u.lineRepresentation());
                getRecords().add(u);
            }
            }
            catch (IOException e) {
            System.out.println("An error occurred.");
            }    
}
    
    public LibrarianUser createRecordFrom(String line){
        String [] lb = line.split(",");
        LibrarianUser u = new LibrarianUser(lb[0],lb[1],lb[2],lb[3],lb[4]);
        System.out.println(u.lineRepresentation());
        //getRecords().add(u);
        return u;
    }
        
}