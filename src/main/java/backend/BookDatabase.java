
package backend;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class BookDatabase extends database {

    public BookDatabase(String filename) {
        super(filename);
    }
    
    public void readFromFile(){
            try{
            File file = new File(getFilename());
            Scanner sc = new Scanner(file);
            while(sc.hasNextLine()){
                String line = sc.nextLine();
                String [] lb = line.split(",");
                Interface u = new Book(lb[0],lb[1],lb[2],lb[3],Integer.parseInt(lb[4]));
               // System.out.println(u.lineRepresentation());
                getRecords().add(u);
            }
            }
            catch (IOException e) {
            System.out.println("An error occurred.");
            }    
    }
    public Book createRecordFrom(String line){
        String [] lb = line.split(",");
        Book u = new Book(lb[0],lb[1],lb[2],lb[3],Integer.parseInt(lb[4]));
        //getRecords().add(u);
        return u;
    }
    
}