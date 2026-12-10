public record BorrowRecord(
    String studentId,
    String bookId,
    String borrowDate,
    String dueDate,
    String returnDate   // null while the loan is still active
) {
    public boolean isActive() {
        return returnDate == null;
    }

    public BorrowRecord returnedOn(String date) {
        return new BorrowRecord(studentId, bookId, borrowDate, dueDate, date);
    }
}
