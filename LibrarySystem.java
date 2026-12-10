import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class LibrarySystem extends JFrame {
    DynamicArray<Book> books = new DynamicArray<>();
    DynamicArray<Student> students = new DynamicArray<>();

    SimpleLinkedList<BorrowRecord> borrowRecords =
            new SimpleLinkedList<>();

    SimpleQueue<Reservation> reservations =
            new SimpleQueue<>();

    LoanService loans = new LoanService(borrowRecords);

    JTextArea output = new JTextArea();   // display only

    public LibrarySystem() {
        setTitle("Library Management System");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        output.setEditable(false);

        addSampleData();

        showLogin();
    }

    void addSampleData() {
        books.add(new Book(
            "B001",
            "Java Basics",
            "John Smith",
            "Programming"
        ));

        books.add(new Book(
            "B002",
            "Database Systems",
            "Jane Doe",
            "Database"
        ));

        books.add(new Book(
            "B003",
            "Data Structures",
            "Mark Lee",
            "Programming"
        ));

        students.add(
            new Student("S001", "Juan Dela Cruz")
        );

        students.add(
            new Student("S002", "Maria Santos")
        );

        students.add(                  new Student("S003", "Pedro Garcia")
        );
    }

    void showLogin() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());

        GridBagConstraints c =
                new GridBagConstraints();

        JLabel title =
                new JLabel("LIBRARY MANAGEMENT SYSTEM");

        title.setFont(
            new Font("Arial", Font.BOLD, 25)
        );

        JTextField username =
                new JTextField(20);

        JPasswordField password =
                new JPasswordField(20);

        JButton login =
                new JButton("LOGIN");

        c.insets =
                new Insets(10, 10, 10, 10);

        c.gridx = 0;
        c.gridy = 0;
        c.gridwidth = 2;

        panel.add(title, c);

        c.gridwidth = 1;
        c.gridy++;

        panel.add(
            new JLabel("Username:"),
            c
        );

        c.gridx = 1;

        panel.add(username, c);

        c.gridx = 0;
        c.gridy++;

        panel.add(
            new JLabel("Password:"),
            c
        );

        c.gridx = 1;

        panel.add(password, c);

        c.gridx = 0;
        c.gridy++;
        c.gridwidth = 2;

        panel.add(login, c);

        setContentPane(panel);

        login.addActionListener(e -> {
            String user =
                    username.getText();

            String pass =
                    new String(password.getPassword());

            if (user.equals("admin")
                        && pass.equals("admin")) {
                showDashboard();
            } else {
                JOptionPane.showMessageDialog(
                    this,
                    "Invalid username or password."
                );
            }
        });

        revalidate();
        repaint();
    }

    void showDashboard() {
        JPanel panel =
                new JPanel(new BorderLayout());

        JLabel title =
                new JLabel(
            "LIBRARY DASHBOARD",
            SwingConstants.CENTER
        );

        title.setFont(
            new Font("Arial", Font.BOLD, 25)
        );

        panel.add(title, BorderLayout.NORTH);

        JPanel stats =
                new JPanel(
            new GridLayout(1, 5, 10, 10)
        );

        int available = 0;
        int borrowed = 0;

        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).isAvailable()) {
                available++;
            } else {
                borrowed++;
            }
        }

        stats.add(
            createStat("Total Books",
                books.size())
        );

        stats.add(
            createStat("Available",
                available)
        );

        stats.add(
            createStat("Borrowed",
                borrowed)
        );

        stats.add(
            createStat("Reserved",
                reservations.size())
        );

        stats.add(
            createStat("Overdue", "N/A")
        );

        panel.add(stats, BorderLayout.CENTER);

        JPanel buttons =
                new JPanel(
            new GridLayout(2, 4, 10, 10)
        );

        JButton booksButton =
                new JButton("Books");

        JButton studentsButton =
                new JButton("Students");

        JButton borrowButton =
                new JButton("Borrow");

        JButton returnButton =
                new JButton("Return");

        JButton reservationButton =
                new JButton("Reservations");

        JButton searchButton =
                new JButton("Search");

        JButton reportsButton =
                new JButton("Reports");

        JButton logoutButton =
                new JButton("Logout");

        buttons.add(booksButton);
        buttons.add(studentsButton);
        buttons.add(borrowButton);
        buttons.add(returnButton);
        buttons.add(reservationButton);
        buttons.add(searchButton);
        buttons.add(reportsButton);
        buttons.add(logoutButton);

        panel.add(buttons, BorderLayout.SOUTH);

        booksButton.addActionListener(
            e -> showBooks()
        );

        studentsButton.addActionListener(
            e -> showStudents()
        );

        borrowButton.addActionListener(
            e -> showBorrow()
        );

        returnButton.addActionListener(
            e -> returnBook()
        );

        reservationButton.addActionListener(
            e -> showReservations()
        );

        searchButton.addActionListener(
            e -> searchBook()
        );

        reportsButton.addActionListener(
            e -> showReport()
        );

        logoutButton.addActionListener(
            e -> showLogin()
        );

        setContentPane(panel);

        revalidate();
        repaint();
    }

    JPanel createStat(String name, int number) {
        return createStat(name, String.valueOf(number));
    }

    JPanel createStat(String name, String value) {
        JPanel panel =
                new JPanel(
            new GridLayout(2, 1)
        );

        panel.setBorder(
            BorderFactory.createLineBorder(
                Color.GRAY
            )
        );

        JLabel nameLabel =
                new JLabel(
            name,
            SwingConstants.CENTER
        );

        JLabel numberLabel =
                new JLabel(
            value,
            SwingConstants.CENTER
        );

        numberLabel.setFont(
            new Font("Arial", Font.BOLD, 25)
        );

        panel.add(nameLabel);
        panel.add(numberLabel);

        return panel;
    }

    void showBooks() {
        JPanel panel =
                new JPanel(new BorderLayout());

        JLabel title =
                new JLabel("BOOK MANAGEMENT");

        title.setFont(
            new Font("Arial", Font.BOLD, 22)
        );

        panel.add(title, BorderLayout.NORTH);

        JPanel form =
                new JPanel(
            new GridLayout(5, 2, 5, 5)
        );

        JTextField id =
                new JTextField();

        JTextField bookTitle =
                new JTextField();

        JTextField author =
                new JTextField();

        JTextField category =
                new JTextField();

        JTextField status =
                new JTextField("Available");

        status.setEditable(false);

        form.add(new JLabel("Book ID:"));
        form.add(id);

        form.add(new JLabel("Title:"));
        form.add(bookTitle);

        form.add(new JLabel("Author:"));
        form.add(author);

        form.add(new JLabel("Category:"));
        form.add(category);

        form.add(new JLabel("Status:"));
        form.add(status);

        panel.add(form, BorderLayout.CENTER);

        JPanel buttons =
                new JPanel();

        JButton add =
                new JButton("ADD");

        JButton update =
                new JButton("UPDATE");

        JButton delete =
                new JButton("DELETE");

        JButton clear =
                new JButton("CLEAR");

        JButton back =
                new JButton("BACK");

        JButton sortByTitle =
                new JButton("SORT BY TITLE");

        buttons.add(add);
        buttons.add(update);
        buttons.add(delete);
        buttons.add(clear);
        buttons.add(sortByTitle);
        buttons.add(back);

        panel.add(buttons, BorderLayout.SOUTH);

        add.addActionListener(e -> {
            if (id.getText().isBlank()
                        || bookTitle.getText().isBlank()
                        || author.getText().isBlank()
                        || category.getText().isBlank()) {
                message(
                    "Please fill in all fields."
                );

                return;
            }

            if (findBook(id.getText()) != null) {
                message(
                    "Book ID already exists."
                );

                return;
            }

            books.add(
                new Book(
                    id.getText().trim(),
                    bookTitle.getText(),
                    author.getText(),
                    category.getText()
                )
            );

            message("Book added.");

            clearFields(
                id,
                bookTitle,
                author,
                category
            );
        });

        update.addActionListener(e -> {
            Book book =
                    findBook(id.getText());

            if (book == null) {
                message("Book not found.");

                return;
            }

            if (bookTitle.getText().isBlank()
                        || author.getText().isBlank()
                        || category.getText().isBlank()) {
                message("Please fill in all fields.");
                return;
            }

            book.setTitle(
                bookTitle.getText()
            );

            book.setAuthor(
                author.getText()
            );

            book.setCategory(
                category.getText()
            );

            message("Book updated.");
        });

        delete.addActionListener(e -> {
            int index =
                    findBookIndex(id.getText());

            if (index == -1) {
                message("Book not found.");

                return;
            }

            Book target = books.get(index);

            if (!target.isAvailable()
                        || reservations.anyMatch(r ->
                    r.bookId().equalsIgnoreCase(target.getId()))) {
                message("Cannot delete: book is borrowed or reserved.");
                return;
            }

            books.remove(index);

            message("Book deleted.");

            clearFields(
                id,
                bookTitle,
                author,
                category
            );
        });

        clear.addActionListener(e ->
            clearFields(
                id,
                bookTitle,
                author,
                category
            )
        );

        sortByTitle.addActionListener(e -> {
            BookMergeSort.sortByTitle(books);
            StringBuilder sorted = new StringBuilder("BOOK CATALOG SORTED BY TITLE\n\n");
            for (int i = 0; i < books.size(); i++) {
                sorted.append(books.get(i)).append("\n");
            }
            output.setText(sorted.toString());
            showOutput("Sorted Book Catalog");
        });

        back.addActionListener(
            e -> showDashboard()
        );

        setContentPane(panel);

        revalidate();
        repaint();
    }

    void showStudents() {
        output.setText("STUDENT RECORDS\n\n");

        for (int i = 0; i < students.size(); i++) {
            output.append(
                students.get(i).id()
                        + " | "
                        + students.get(i).name()
                        + "\n"
            );
        }

        showOutput("Students");
    }

    void showBorrow() {
        JPanel panel =
                new JPanel(new BorderLayout());

        JLabel title =
                new JLabel("BORROW BOOK");

        title.setFont(
            new Font("Arial", Font.BOLD, 22)
        );

        panel.add(title, BorderLayout.NORTH);

        JPanel form =
                new JPanel(
            new GridLayout(4, 2, 10, 10)
        );

        JTextField studentID =
                new JTextField();

        JTextField bookID =
                new JTextField();

        JTextField borrowDate =
                new JTextField(
            LocalDate.now().toString()
        );

        JTextField dueDate =
                new JTextField(
            LocalDate.now()
                    .plusDays(7)
                    .toString()
        );

        borrowDate.setEditable(false);
        dueDate.setEditable(false);

        form.add(
            new JLabel("Student ID:")
        );

        form.add(studentID);

        form.add(
            new JLabel("Book ID:")
        );

        form.add(bookID);

        form.add(
            new JLabel("Borrow Date:")
        );

        form.add(borrowDate);

        form.add(
            new JLabel("Due Date:")
        );

        form.add(dueDate);

        panel.add(form, BorderLayout.CENTER);

        JButton borrow =
                new JButton("BORROW");

        JButton back =
                new JButton("BACK");

        JPanel bottom =
                new JPanel();

        bottom.add(borrow);
        bottom.add(back);

        panel.add(
            bottom,
            BorderLayout.SOUTH
        );

        borrow.addActionListener(e -> {
            Student student =
                    findStudent(
                studentID.getText()
            );

            Book book =
                    findBook(
                bookID.getText()
            );

            if (student == null) {
                message(
                    "Student not found."
                );

                return;
            }

            if (book == null) {
                message(
                    "Book not found."
                );

                return;
            }

            if (!book.isAvailable()) {
                message(
                    "Book is already borrowed."
                );

                return;
            }

            if (!loans.borrow(student, book, LocalDate.now())) {
                message("Book is already borrowed.");
                return;
            }

            message(
                "Book borrowed successfully."
            );

            showDashboard();
        });

        back.addActionListener(
            e -> showDashboard()
        );

        setContentPane(panel);

        revalidate();
        repaint();
    }

    void returnBook() {
        String bookID =
                JOptionPane.showInputDialog(
            this,
            "Enter Book ID:"
        );

        if (bookID == null) {
            return;
        }

        Book book =
                findBook(bookID);

        if (book == null) {
            message("Book not found.");

            return;
        }

        if (book.isAvailable()) {
            message(
                "This book is not borrowed."
            );

            return;
        }

        if (!loans.returnBook(book, LocalDate.now())) {
            message("No active loan found for this book.");
            return;
        }

        message(
            "Book returned successfully."
        );

        showDashboard();
    }

    void showReservations() {
        JPanel panel =
                new JPanel(new BorderLayout());

        JLabel title =
                new JLabel("BOOK RESERVATION");

        title.setFont(
            new Font("Arial", Font.BOLD, 22)
        );

        panel.add(title, BorderLayout.NORTH);

        JTextArea queue =
                new JTextArea();

        queue.setEditable(false);

        queue.setText(
            "RESERVATION QUEUE\n\n"
                    + reservations.display()
        );

        panel.add(
            new JScrollPane(queue),
            BorderLayout.CENTER
        );

        JPanel buttons =
                new JPanel();

        JButton add =
                new JButton("ADD RESERVATION");

        JButton remove =
                new JButton("REMOVE");

        JButton back =
                new JButton("BACK");

        JButton sortByTitle =
                new JButton("SORT BY TITLE");

        buttons.add(add);
        buttons.add(remove);
        buttons.add(back);

        panel.add(
            buttons,
            BorderLayout.SOUTH
        );

        add.addActionListener(e -> {
            String studentID =
                    JOptionPane.showInputDialog(
                this,
                "Enter Student ID:"
            );

            String bookID =
                    JOptionPane.showInputDialog(
                this,
                "Enter Book ID:"
            );

            if (studentID == null
                        || bookID == null) {
                return;
            }

            if (findStudent(studentID) == null) {
                message(
                    "Student not found."
                );

                return;
            }

            if (findBook(bookID) == null) {
                message(
                    "Book not found."
                );

                return;
            }

            reservations.enqueue(
                new Reservation(
                    findStudent(studentID).id(),
                    findBook(bookID).getId()
                )
            );

            message(
                "Reservation added to queue."
            );

            showReservations();
        });

        remove.addActionListener(e -> {
            Reservation reservation =
                    reservations.dequeue();

            if (reservation == null) {
                message(
                    "Reservation queue is empty."
                );

                return;
            }

            message(
                "Removed: "
                        + reservation.studentId()
            );

            showReservations();
        });

        back.addActionListener(
            e -> showDashboard()
        );

        setContentPane(panel);

        revalidate();
        repaint();
    }

    void searchBook() {
        String id =
                JOptionPane.showInputDialog(
            this,
            "Enter Book ID:"
        );

        if (id == null) {
            return;
        }

        Book book =
                findBook(id);

        if (book == null) {
            message("Book not found.");

            return;
        }

        message(
            "Book Found\n\n"
                    + "ID: " + book.getId()
                    + "\nTitle: " + book.getTitle()
                    + "\nAuthor: " + book.getAuthor()
                    + "\nCategory: " + book.getCategory()
                    + "\nStatus: "
                    + (book.isAvailable()
                        ? "Available"
                        : "Borrowed")
        );
    }

    void showReport() {
        int available = 0;
        int borrowed = 0;

        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).isAvailable()) {
                available++;
            } else {
                borrowed++;
            }
        }

        output.setText(
            "LIBRARY REPORT\n\n"
                    + "Total Books: "
                    + books.size()
                    + "\nAvailable: "
                    + available
                    + "\nBorrowed: "
                    + borrowed
                    + "\nReservations: " + reservations.size()
                    + "\nActive Loans: "
                    + loans.activeCount()
                    + "\nBorrow Records (all): "
                    + borrowRecords.size()
        );

        showOutput("Reports");
    }

    Book findBook(String id) {
        id = id.trim();

        for (int i = 0; i < books.size(); i++) {
            if (books.get(i)
                        .getId()
                        .equalsIgnoreCase(id)) {
                return books.get(i);
            }
        }

        return null;
    }

    int findBookIndex(String id) {
        id = id.trim();

        for (int i = 0; i < books.size(); i++) {
            if (books.get(i)
                        .getId()
                        .equalsIgnoreCase(id)) {
                return i;
            }
        }

        return -1;
    }

    Student findStudent(String id) {
        id = id.trim();

        for (int i = 0; i < students.size(); i++) {
            if (students.get(i)
                        .id()
                        .equalsIgnoreCase(id)) {
                return students.get(i);
            }
        }

        return null;
    }

    void clearFields(
        JTextField id,
        JTextField title,
        JTextField author,
        JTextField category
    ) {
        id.setText("");
        title.setText("");
        author.setText("");
        category.setText("");
    }

    void showOutput(String title) {
        JPanel panel =
                new JPanel(new BorderLayout());

        JLabel label =
                new JLabel(title);

        label.setFont(
            new Font("Arial", Font.BOLD, 22)
        );

        panel.add(
            label,
            BorderLayout.NORTH
        );

        panel.add(
            new JScrollPane(output),
            BorderLayout.CENTER
        );

        JButton back =
                new JButton("BACK");

        back.addActionListener(
            e -> showDashboard()
        );

        panel.add(
            back,
            BorderLayout.SOUTH
        );

        setContentPane(panel);

        revalidate();
        repaint();
    }

    void message(String text) {
        JOptionPane.showMessageDialog(
            this,
            text
        );
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LibrarySystem system =
                    new LibrarySystem();

            system.setVisible(true);
        });
    }
}
