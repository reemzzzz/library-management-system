
package backend;
public class LibrarianUser implements Interface {
    private String librarianId;
    private String name;
    private String email;
    private String address;
    private String phoneNumber;
    public LibrarianUser(String librarianId, String name, String email, String address, String phoneNumber){
    this.librarianId=librarianId;
    this.name= name;
    this.email=email;
    this.address=address;
    this.phoneNumber=phoneNumber;
}
    public void setLibrarianId(String librarianId){
        this.librarianId=librarianId;
    }
    public String getLibrarianId(){
        return librarianId;
    }
    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
    public void setEmail(String email){
        this.email=email;
    }
    public String getEmail(){
        return email;
    }
    public void setAddress(String address){
        this.address=address;
    }
    public String getAddress(){
        return address;
    }
    public void setPhoneNumber(String phoneNumber){
        this.phoneNumber=phoneNumber;
    }
    public String getPhoneNumber(){
        return phoneNumber;
    }
    @Override
    public String getSearchKey(){
        return this.librarianId;
    }


    @Override
    public String lineRepresentation() {
        String s=this.librarianId+","+this.name + "," + this.email+","+this.address+","+this.phoneNumber;
        return s;
    }
    
}