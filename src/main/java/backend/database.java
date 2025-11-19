
package backend;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

abstract public class database {
    private ArrayList<Interface> records;
    private String filename;
    
    public database(String filename){
        this.records = new ArrayList<>();
        this.filename=filename;
    }
    public void setFilename(String filename){
        this.filename=filename;
    }
    public String getFilename(){
        return filename;
    }
    public ArrayList<Interface> getRecords(){
        return records;
    }
    

    public ArrayList<Interface> returnAllRecords(){
        return records;
    }
    public boolean contains(String key ){
        boolean check = false;
        for (int i = 0; i < records.size(); i++) {
            String k = records.get(i).getSearchKey();
            if(k == null ? key == null : k.equals(key)){
                check = true;
                break;
            }   
        }
        return check;
    }
    public Interface getRecord(String key){
        boolean check = false;
        int c=0;
        for (int i = 0; i < records.size(); i++) {
            String k = records.get(i).getSearchKey();
            if(k == null ? key == null : k.equals(key)){
                check = true;
                c=i;
                break;
            }  
        }
        if(check==true)
        {
            return records.get(c);
        }
        return null;
    }
    public void insertRecord(Interface record){
        this.records.add(record);
        //System.out.println(records);
    }
    public void deleteRecord(String key){
        for (int i = 0; i < records.size(); i++) {
            String k = records.get(i).getSearchKey();
            if(k == null ? key == null : k.equals(key)){
                records.remove(i);
                break;
            }   
        }
    }
    public void saveToFile(){
        try {
            //File myFoo = new File(filename);
            FileWriter fooWriter = new FileWriter(filename, false); 
            int i;
            for ( i = 0; i < records.size()-1; i++){
                fooWriter.write(records.get(i).lineRepresentation()+"\n");
            }
            fooWriter.write(records.get(i).lineRepresentation());
            fooWriter.close();
        }
        catch(IOException e){
            System.out.println("An error occurred.");
        }
    }
       
    
}