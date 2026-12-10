import java.time.LocalDate;

/** Borrow and return rules, kept apart from the GUI so they can be tested directly. */
public class LoanService {
    public static final int LOAN_DAYS = 7;

    private final SimpleLinkedList<BorrowRecord> records;

    public LoanService(SimpleLinkedList<BorrowRecord> records) {
        this.records = records;
    }

    /** O(m) for m borrowing records. */
    public BorrowRecord findActiveLoan(String bookId) {
        return records.find(
            r -> r.isActive() && r.bookId().equalsIgnoreCase(bookId));
    }

    /** Returns false, changing nothing, if the copy is already on loan. */
    public boolean borrow(Student student, Book book, LocalDate today) {
        if (!book.isAvailable() || findActiveLoan(book.getId()) != null) {
            return false;
        }

        records.add(new BorrowRecord(
            student.id(),
            book.getId(),
            today.toString(),
            today.plusDays(LOAN_DAYS).toString(),
            null));
        book.setAvailable(false);
        return true;
    }

    /** Returns false, changing nothing, if the book has no active loan. */
    public boolean returnBook(Book book, LocalDate today) {
        BorrowRecord active = findActiveLoan(book.getId());

        if (active == null) {
            return false;
        }

        records.replace(active, active.returnedOn(today.toString()));
        book.setAvailable(true);
        return true;
    }

    /** O(m). */
    public int activeCount() {
        return records.count(BorrowRecord::isActive);
    }
}
