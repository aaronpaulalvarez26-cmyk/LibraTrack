import java.time.LocalDate;

/** Assertion-style tests for the data structures and loan rules. Run: java LibraryTests */
public class LibraryTests {
    static int passed, failed;

    static void check(String id, boolean ok, String what) {
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS " : "FAIL ") + id + " " + what);
    }

    static boolean outOfBounds(Runnable r) {
        try { r.run(); return false; } catch (IndexOutOfBoundsException e) { return true; }
    }

    static String joined(DynamicArray<Integer> a) {
        StringBuilder s = new StringBuilder();
        for (int i = 0; i < a.size(); i++) s.append(a.get(i)).append(',');
        return s.toString();
    }

    public static void main(String[] args) {
        DynamicArray<Integer> a = new DynamicArray<>();
        check("DA-01", a.size() == 0 && a.isEmpty(), "new array is empty");
        for (int i = 1; i <= 11; i++) a.add(i);
        check("DA-02", joined(a).equals("1,2,3,4,5,6,7,8,9,10,11,"), "elements kept past capacities 5 and 10");
        check("DA-03", a.get(0) == 1 && a.get(5) == 6 && a.get(10) == 11, "get first, middle, last");
        check("DA-04", outOfBounds(() -> a.get(-1)) && outOfBounds(() -> a.get(11))
                    && outOfBounds(() -> a.set(11, 0)) && outOfBounds(() -> a.remove(11)), "invalid indexes rejected");
        a.set(5, 60);
        check("DA-05", joined(a).equals("1,2,3,4,5,60,7,8,9,10,11,"), "set changes only its target");
        a.remove(0); a.remove(4); a.remove(a.size() - 1);
        check("DA-06", joined(a).equals("2,3,4,5,7,8,9,10,"), "remove beginning, middle, end");

        SimpleLinkedList<String> l = new SimpleLinkedList<>();
        check("LL-01", l.size() == 0 && !l.contains("x") && !l.remove("x")
                    && l.find(s -> true) == null && l.display().isEmpty(), "empty list is safe");
        l.add("A"); l.add("B"); l.add("C");
        check("LL-02", l.display().equals("A\nB\nC\n") && l.size() == 3, "append and traversal order");
        check("LL-03", "B".equals(l.find("B"::equals)) && l.find("Z"::equals) == null, "find hit and miss");
        check("LL-04", l.replace("B", "b") && !l.replace("Z", "z") && l.display().equals("A\nb\nC\n"), "replace keeps position");
        check("LL-05", l.remove("A") && l.remove("C") && l.display().equals("b\n") && l.size() == 1, "remove head and tail");
        check("LL-06", l.count("b"::equals) == 1, "count matches");

        SimpleQueue<String> q = new SimpleQueue<>();
        check("Q-01", q.isEmpty() && q.dequeue() == null && q.peek() == null && q.size() == 0, "empty queue is safe");
        q.enqueue("A");
        check("Q-02", "A".equals(q.peek()) && q.size() == 1, "enqueue into empty queue; peek keeps item");
        check("Q-03", "A".equals(q.dequeue()) && q.isEmpty() && q.size() == 0, "one item to empty");
        q.enqueue("B"); q.enqueue("C"); q.enqueue("D");
        check("Q-04", q.display().equals("1. B\n2. C\n3. D\n"), "rear works after emptying; order kept");
        check("Q-05", "B".equals(q.dequeue()) && "C".equals(q.dequeue()) && q.size() == 1, "FIFO removal and size");
        check("Q-06", q.anyMatch("D"::equals) && !q.anyMatch("B"::equals) && q.size() == 1, "anyMatch does not modify");

        SimpleLinkedList<BorrowRecord> records = new SimpleLinkedList<>();
        LoanService loans = new LoanService(records);
        Student s1 = new Student("S001", "One"), s2 = new Student("S002", "Two");
        Book b1 = new Book("B001", "T1", "A", "C"), b2 = new Book("B002", "T2", "A", "C");
        LocalDate d = LocalDate.of(2026, 12, 28);

        check("LN-01", !loans.returnBook(b1, d) && records.size() == 0 && b1.isAvailable(), "return with no loan rejected");
        check("LN-02", loans.borrow(s1, b1, d) && !b1.isAvailable() && loans.activeCount() == 1, "borrow opens one active loan");
        check("LN-03", loans.findActiveLoan("b001").dueDate().equals("2027-01-04"), "due date is +7 calendar days across a year end");
        check("LN-04", !loans.borrow(s2, b1, d) && records.size() == 1, "second active loan rejected");
        loans.borrow(s2, b2, d);
        check("LN-05", loans.returnBook(b1, d.plusDays(2)) && b1.isAvailable() && loans.findActiveLoan("B001") == null, "return closes the loan");
        BorrowRecord closed = records.find(r -> r.bookId().equals("B001"));
        check("LN-06", records.size() == 2 && "2026-12-30".equals(closed.returnDate()), "history and return date kept");
        check("LN-07", loans.findActiveLoan("B002") != null && !b2.isAvailable(), "other loan unaffected");
        check("LN-08", !loans.returnBook(b1, d.plusDays(3)), "double return rejected");
        check("LN-09", loans.borrow(s2, b1, d) && loans.returnBook(b1, d) && loans.borrow(s1, b1, d)
                    && records.count(r -> r.bookId().equals("B001") && r.isActive()) == 1
                    && loans.findActiveLoan("B001").studentId().equals("S001"), "repeat cycles leave only newest loan active");

        DynamicArray<Book> catalog = new DynamicArray<>();
        catalog.add(new Book("B03", "Zulu", "A", "C"));
        catalog.add(new Book("B01", "alpha", "A", "C"));
        catalog.add(new Book("B02", "ALPHA", "A", "C"));
        BookMergeSort.sortByTitle(catalog);
        check("MS-01", catalog.get(0).getId().equals("B01")
                    && catalog.get(1).getId().equals("B02")
                    && catalog.get(2).getId().equals("B03"),
                    "sorts titles case-insensitively and preserves equal-title order");
        DynamicArray<Book> emptyCatalog = new DynamicArray<>();
        BookMergeSort.sortByTitle(emptyCatalog);
        check("MS-02", emptyCatalog.isEmpty(), "empty catalog is safe");
        DynamicArray<Book> oneBook = new DynamicArray<>();
        oneBook.add(new Book("B01", "Solo", "A", "C"));
        BookMergeSort.sortByTitle(oneBook);
        check("MS-03", oneBook.size() == 1 && oneBook.get(0).getTitle().equals("Solo"),
                    "single-book catalog remains unchanged");
        DynamicArray<Book> alreadySorted = new DynamicArray<>();
        alreadySorted.add(new Book("B01", "A", "A", "C"));
        alreadySorted.add(new Book("B02", "B", "A", "C"));
        alreadySorted.add(new Book("B03", "C", "A", "C"));
        BookMergeSort.sortByTitle(alreadySorted);
        check("MS-04", alreadySorted.get(0).getTitle().equals("A")
                    && alreadySorted.get(2).getTitle().equals("C"),
                    "already sorted input remains correctly ordered");

        System.out.println("\n" + passed + " passed, " + failed + " failed");
        if (failed > 0) System.exit(1);
    }
}
