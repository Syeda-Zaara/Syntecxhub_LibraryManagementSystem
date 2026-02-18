import java.util.LinkedList;

public class Library {
    LinkedList<Book> books = new LinkedList<>();
    public void addBook(Book book){
        for(Book b: books){
            if(b.bookId == book.bookId){
             System.out.println("Book ID already exists");
             return;
            }
        }
        books.add(book);
        System.out.println("Book Added Successfully!");
    }
    public void removeBook(int bookId){
        for(Book b:books){
            if(b.bookId == bookId){
                books.remove(b);
                System.out.println("Book Removed Successfully!");
                return;
            }
        }
        System.out.println("Book Not Found!");
    }
    public void searchBook(int bookId){
        for(Book b:books){
            if(b.bookId == bookId){
                System.out.println("Book Found:");
                b.displayBook();
                return;
            }
        }
        System.out.println("Book Not Found!");
    }
    public void displayBooks(){
        if(books.isEmpty()){
            System.out.println("No Book Available!");
            return;
        }
        System.out.println("\nLibrary Books:");
        for(Book b:books){
            b.displayBook();
        }
    }
}
