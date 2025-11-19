
package backend;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDate;

public class StudentBookDatabase extends database {

    public StudentBookDatabase(String filename) {
        super(filename);
    }

     
     public void readFromFile(){
            try{
            File file = new File(getFilename());
            Scanner sc = new Scanner(file);
            
            while(sc.hasNextLine()){
                
                String line = sc.nextLine();
                String [] lb = line.split(",");
                String date = lb[2];
                LocalDate borrowDate = LocalDate.parse(date);
                StudentBook sb = new StudentBook(lb[0],lb[1],borrowDate);
                getRecords().add(sb);
            }
            }
            catch (IOException e) { 
            System.out.println("An error occurred.");
            }    
    }
     public StudentBook createRecordFrom(String line){
         
        String [] lb = line.split(",");
        String date = lb[2];
        LocalDate borrowDate = LocalDate.parse(date);
        StudentBook sb = new StudentBook(lb[0],lb[1],borrowDate);
        //getRecords().add(sb);
        return sb;
    }
     
     
}