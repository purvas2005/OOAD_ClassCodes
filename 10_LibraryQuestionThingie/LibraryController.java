public class LibraryController
{
    private Library library = new Library();

    public void addBook(String title, String author)
    {
        library.addBook(new Book(title, author));
    }

    public void registerUser(int id, String name)
    {
        library.registerUser(new User(id, name));
    }

    public void displayAvailableBooks()
    {
        System.out.println("Available Books:");
        for (Book book : library.getAvailableBooks())
        {
            System.out.println("- " + book.getTitle() + " by " + book.getAuthor());
        }
    }

    public void borrowBook(int userId, String bookTitle)
    {
        if (library.borrowBook(userId, bookTitle))
        {
            System.out.println("Book borrowed successfully.");
        }
        else
        {
            System.out.println("Failed to borrow book. It may not be available.");
        }
    }

    public void returnBook(int userId, String bookTitle)
    {
        if (library.returnBook(userId, bookTitle))
        {
            System.out.println("Book returned successfully.");
        }
        else
        {
            System.out.println("Failed to return book. It may not be borrowed by the user.");
        }
    }

    public void displayUserDetails(int userId)
    {
        User user = library.getUser(userId);
        if (user != null)
        {
            System.out.println("User Details:");
            System.out.println("ID: " + user.getId());
            System.out.println("Name: " + user.getName());
            System.out.println("Borrowed Books:");
            for (Book book : user.getBorrowedBooks())
            {
                System.out.println("- " + book.getTitle() + " by " + book.getAuthor());
            }
        }
        else
        {
            System.out.println("User not found.");
        }
    }
}
