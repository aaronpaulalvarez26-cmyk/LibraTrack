LIBRATRACK - REVISED JAVA SOURCE

Files
- LibrarySystem.java: Java Swing application and GUI event handlers
- DynamicArray.java: custom resizable array for books and students
- SimpleLinkedList.java: custom linked list for borrowing records
- SimpleQueue.java: custom FIFO reservation queue
- LoanService.java: borrowing and returning rules
- BookMergeSort.java: stable Merge Sort by book title (divide-and-conquer)
- Book.java, Student.java, BorrowRecord.java, Reservation.java: data models
- LibraryTests.java: repeatable correctness tests
- Benchmark.java: timing harness (four input sizes, five warm-ups, ten measured trials)

Compile all files:
  javac *.java

Run the GUI:
  java LibrarySystem

Run correctness tests:
  java LibraryTests

Run performance benchmark:
  java Benchmark

Prototype login:
  username: admin
  password: admin

Verified in the supplied environment:
  Java: OpenJDK 21.0.12.1
  LibraryTests: 31 passed, 0 failed

Important scope notes:
- Merge Sort is implemented and connected to the book catalog's Sort by Title control.
  Confirm with the instructor that Merge Sort satisfies the group's approved advanced-technique
  selection before claiming that requirement is accepted.
- Reservations still use one general FIFO queue; separate per-title queues and automatic
  reservation hand-off after a return are not implemented.
- Records are held in memory and reset when the program restarts.
- Login credentials are hard-coded for prototype demonstration only.
- Overdue/fine computation, renewal, and permanent storage are not implemented.
- GUI screenshots and a benchmark run on the group's actual presentation computer must be
  captured by the group. Benchmark timings vary by computer and runtime.
