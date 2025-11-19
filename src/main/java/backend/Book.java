
package backend;

public class Book implements Interface {
    private String bookId, title, authorName, publisherName;
    private int quantity;
    public Book(String id, String title, String authorName, String publisherName, int quantity){
        this.bookId = id;
        this.title=title;
        this.authorName=authorName;
        this.publisherName=publisherName;
        this.quantity=quantity;
    }
    public void setBookId(String bookId){
        this.bookId=bookId;
    }
    public String getBookId(){
        return bookId;
    }
    public void setTiltle(String title){
        this.title=title;
    }
    public String getTitle(){
        return title;
    }
    public void setAuthorName(String authorName){
        this.authorName=authorName;
    }
    public String getAuthorName(){
        return authorName;
    }
    public void setPublisherName(String publisherName){
        this.publisherName=publisherName;
    }
    public String getPublisherName(){
        return publisherName;
    }
    public int getQuantity(){
        return this.quantity;
    }
    public void setQuantity(int quantity){
        this.quantity=quantity;
    }
    @Override
    public String lineRepresentation(){
        String s=this.bookId+","+this.title + "," + this.authorName+","+this.publisherName+","+this.quantity;
        return s;
    }
    @Override
    public String getSearchKey(){
        return this.bookId;
    }
    
    
}