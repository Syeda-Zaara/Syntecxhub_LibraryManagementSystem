import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Library library=new Library();
        int choice;
        do { 
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Search Book");
            System.out.println("4. Display Books");
            System.out.println("5. Exit");
            System.out.println("Enter Choice: ");

        try {
                choice=sc.nextInt();
                switch (choice){
                    case 1:
                        System.out.println("Enter Book ID: ");
                        int id=sc.nextInt();
                        sc.nextLine();
                        System.out.println("Enter Title: ");
                        String title=sc.nextLine();
                        System.out.println("Enter Author: ");
                        String author=sc.nextLine();
                        library.addBook(new Book(id,title,author));
                        break;
                    case 2:
                        System.out.println("Enter Book ID to Remove: ");
                        int removeId=sc.nextInt();
                        library.removeBook(removeId);
                        break;
                    case 3:
                        System.out.println("Enter Book ID to Search: ");
                        int searchId=sc.nextInt();
                        library.searchBook(searchId);
                        break;
                    case 4:
                        library.displayBooks();
                        break;
                    case 5:
                        System.out.println("Thank You!");
                        break;
                    default:
                        System.out.println("Invalid Choice!");
                }
        }catch(Exception e){
            System.out.println("Invalid Input! Try Again.");
            sc.nextLine();
            choice=0;
        }
        } while (choice!=5);
        sc.close();
    }
}
