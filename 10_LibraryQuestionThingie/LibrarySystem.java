public class LibrarySystem
{

    public static void main(String[] args)
    {

        LibraryController controller = new LibraryController();

        controller.addBook("The Great Gatsby", "F. Scott Fitzgerald");
        controller.addBook("To Kill a Mockingbird", "Harper Lee");


        controller.registerUser(1, "Alice");

        controller.displayAvailableBooks();

        controller.borrowBook(1, "The Great Gatsby");

        controller.displayAvailableBooks();

        controller.displayUserDetails(1);

        controller.returnBook(1, "The Great Gatsby");

    }
    
}