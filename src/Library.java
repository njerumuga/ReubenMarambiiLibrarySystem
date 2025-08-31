import java.util.*;

public class Library {
    private List<Book> books;
    private List<Member> members;
    private List<Transaction> transactions;

    public Library() {
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
        this.transactions = new ArrayList<>();
    }

    // Add a book
    public void addBook(Book book) {
        books.add(book);
        System.out.println("✅ Book added: " + book);
    }

    // Register member
    public void registerMember(Member member) {
        members.add(member);
        System.out.println("✅ Member registered: " + member);
    }

    // Borrow a book
    public void borrowBook(String memberId, String isbn) {
        Member member = findMember(memberId);
        Book book = findBook(isbn);

        if (member == null) {
            System.out.println("❌ Member not found!");
            return;
        }
        if (book == null || book.getCopies() == 0) {
            System.out.println("❌ Book not available!");
            return;
        }

        book.setCopies(book.getCopies() - 1);
        transactions.add(new Transaction(memberId, isbn));
        System.out.println("📖 Book borrowed successfully!");
    }

    // Return a book
    public void returnBook(String memberId, String isbn) {
        for (Transaction t : transactions) {
            if (t.getMemberId().equals(memberId) && t.getIsbn().equals(isbn) && t.getReturnDate() == null) {
                t.setReturnDate(java.time.LocalDate.now());
                Book book = findBook(isbn);
                if (book != null) {
                    book.setCopies(book.getCopies() + 1);
                }
                System.out.println("✅ Book returned successfully!");
                return;
            }
        }
        System.out.println("❌ No matching borrow record found!");
    }

    // Search for a book
    public void searchBook(String keyword) {
        books.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(keyword.toLowerCase()) ||
                        b.getAuthor().toLowerCase().contains(keyword.toLowerCase()) ||
                        b.getIsbn().equalsIgnoreCase(keyword))
                .forEach(System.out::println);
    }

    // Show all transactions
    public void showTransactions() {
        transactions.forEach(System.out::println);
    }

    // Helpers
    private Book findBook(String isbn) {
        return books.stream().filter(b -> b.getIsbn().equals(isbn)).findFirst().orElse(null);
    }

    private Member findMember(String id) {
        return members.stream().filter(m -> m.getMemberId().equals(id)).findFirst().orElse(null);
    }
}
