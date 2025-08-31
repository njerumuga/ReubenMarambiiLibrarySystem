import java.time.LocalDate;

public class Transaction {
    private String memberId;
    private String isbn;
    private LocalDate borrowDate;
    private LocalDate returnDate;

    public Transaction(String memberId, String isbn) {
        this.memberId = memberId;
        this.isbn = isbn;
        this.borrowDate = LocalDate.now();
        this.returnDate = null;
    }

    public String getMemberId() { return memberId; }
    public String getIsbn() { return isbn; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getReturnDate() { return returnDate; }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    @Override
    public String toString() {
        return String.format("Member %s borrowed %s on %s, Returned: %s",
                memberId, isbn, borrowDate,
                (returnDate == null ? "Not yet returned" : returnDate.toString()));
    }
}
