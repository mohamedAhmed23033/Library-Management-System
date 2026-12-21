package library.ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import library.adapter.LegacyThermalPrinter;
import library.adapter.ReceiptPrinter;
import library.adapter.ThermalPrinterAdapter;
import library.db.DatabaseConnection;
import library.decorator.BasicBorrowService;
import library.decorator.BorrowService;
import library.decorator.ExtendedPeriodDecorator;
import library.decorator.GiftWrapDecorator;
import library.factory.BookFactory;
import library.factory.UserFactory;
import library.logger.Logger;
import library.model.Book;
import library.model.User;
import library.proxy.LibraryReportProxy;

/**
 * GUI for Library Management System using strictly 5 Design Patterns:
 * 1. Singleton (DatabaseConnection, Logger)
 * 2. Factory (BookFactory, UserFactory)
 * 3. Decorator (BorrowService, ExtendedPeriodDecorator, GiftWrapDecorator)
 * 4. Proxy (LibraryReportProxy)
 * 5. Adapter (ThermalPrinterAdapter)
 */
public class LibraryFrame extends JFrame {

    private final Map<String, Book> books = new HashMap<>();
    private final Map<String, User> users = new HashMap<>();
    private final Map<String, String> activeBorrowings = new HashMap<>();
    private final ReceiptPrinter receiptPrinter = new ThermalPrinterAdapter(new LegacyThermalPrinter());

    private JTextField bookIdField, bookTitleField, bookAuthorField;
    private JComboBox<String> bookCategoryBox;

    private JTextField userIdField, userNameField;
    private JComboBox<String> userRoleBox;

    private JTextField txBookIdField, txUserIdField, overdueDaysField;
    private JCheckBox extendPeriodCheck, giftWrapCheck;

    private JTextArea outputArea;

    public LibraryFrame() {
        DatabaseConnection.getInstance();
        Logger.getInstance().log("Application started with 5 Design Patterns.");
        initComponents();
        seedSampleData();
    }

    private void initComponents() {
        setTitle("Library Management System - 5 Design Patterns");
        setSize(950, 660);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel topPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        topPanel.add(createBookPanel());
        topPanel.add(createUserPanel());
        topPanel.add(createTransactionPanel());

        add(topPanel, BorderLayout.NORTH);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton adminReportBtn = new JButton("Admin Report (Proxy)");
        JButton listBooksBtn = new JButton("Show All Books");
        JButton listUsersBtn = new JButton("Show All Users");
        JButton clearLogBtn = new JButton("Clear Output");

        adminReportBtn.addActionListener(e -> {
            String requesterId = JOptionPane.showInputDialog(this, "Enter Your User ID (Try U1 vs U2):");
            if (requesterId != null && !requesterId.trim().isEmpty()) {
                User requester = users.get(requesterId.trim());
                LibraryReportProxy proxy = new LibraryReportProxy(
                        requester,
                        new ArrayList<>(books.values()),
                        new ArrayList<>(users.values())
                );
                appendOutput(proxy.generateReport());
            }
        });

        listBooksBtn.addActionListener(e -> {
            appendOutput("--- Books List ---");
            for (Book b : books.values()) {
                appendOutput(b.toString());
            }
        });

        listUsersBtn.addActionListener(e -> {
            appendOutput("--- Users List ---");
            for (User u : users.values()) {
                appendOutput(u.toString());
            }
        });

        clearLogBtn.addActionListener(e -> outputArea.setText(""));

        bottomPanel.add(adminReportBtn);
        bottomPanel.add(listBooksBtn);
        bottomPanel.add(listUsersBtn);
        bottomPanel.add(clearLogBtn);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private JPanel createBookPanel() {
        JPanel panel = new JPanel(new GridLayout(5, 2, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Add Book (Factory)"));

        bookIdField = new JTextField();
        bookTitleField = new JTextField();
        bookAuthorField = new JTextField();
        bookCategoryBox = new JComboBox<>(new String[]{
            "Software Engineering", "Management", "Artificial Intelligence"
        });

        JButton addBtn = new JButton("Add Book");
        addBtn.addActionListener(e -> {
            try {
                Book book = BookFactory.createBook(
                        (String) bookCategoryBox.getSelectedItem(),
                        bookIdField.getText().trim(),
                        bookTitleField.getText().trim(),
                        bookAuthorField.getText().trim()
                );
                books.put(book.getId(), book);
                logAndDisplay("Added book: " + book);
                bookIdField.setText("");
                bookTitleField.setText("");
                bookAuthorField.setText("");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        panel.add(new JLabel("Book ID:"));
        panel.add(bookIdField);
        panel.add(new JLabel("Title:"));
        panel.add(bookTitleField);
        panel.add(new JLabel("Author:"));
        panel.add(bookAuthorField);
        panel.add(new JLabel("Category:"));
        panel.add(bookCategoryBox);
        panel.add(new JLabel(""));
        panel.add(addBtn);
        return panel;
    }

    private JPanel createUserPanel() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Register User (Factory)"));

        userIdField = new JTextField();
        userNameField = new JTextField();
        userRoleBox = new JComboBox<>(new String[]{"Regular User", "Admin"});

        JButton addUserBtn = new JButton("Register User");
        addUserBtn.addActionListener(e -> {
            try {
                User user = UserFactory.createUser(
                        (String) userRoleBox.getSelectedItem(),
                        userIdField.getText().trim(),
                        userNameField.getText().trim()
                );
                users.put(user.getId(), user);
                logAndDisplay("Registered user: " + user);
                userIdField.setText("");
                userNameField.setText("");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        panel.add(new JLabel("User ID:"));
        panel.add(userIdField);
        panel.add(new JLabel("Name:"));
        panel.add(userNameField);
        panel.add(new JLabel("Role:"));
        panel.add(userRoleBox);
        panel.add(new JLabel(""));
        panel.add(addUserBtn);
        return panel;
    }

    private JPanel createTransactionPanel() {
        JPanel panel = new JPanel(new GridLayout(5, 2, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Borrow / Return (Decorator & Adapter)"));

        txBookIdField = new JTextField();
        txUserIdField = new JTextField();
        overdueDaysField = new JTextField("0");
        extendPeriodCheck = new JCheckBox("+7 Days ($10)");
        giftWrapCheck = new JCheckBox("Cover Wrap ($5)");

        JButton borrowBtn = new JButton("Borrow");
        borrowBtn.addActionListener(e -> handleBorrow());

        JButton returnBtn = new JButton("Return");
        returnBtn.addActionListener(e -> handleReturn());

        panel.add(new JLabel("Book ID:"));
        panel.add(txBookIdField);
        panel.add(new JLabel("User ID:"));
        panel.add(txUserIdField);
        panel.add(extendPeriodCheck);
        panel.add(giftWrapCheck);
        panel.add(new JLabel("Overdue Days:"));
        panel.add(overdueDaysField);
        panel.add(borrowBtn);
        panel.add(returnBtn);
        return panel;
    }

    private void handleBorrow() {
        String bookId = txBookIdField.getText().trim();
        String userId = txUserIdField.getText().trim();
        Book book = books.get(bookId);
        User user = users.get(userId);

        if (book == null || user == null) {
            JOptionPane.showMessageDialog(this, "Invalid Book ID or User ID.");
            return;
        }
        if (!book.isAvailable()) {
            JOptionPane.showMessageDialog(this, "Book is already borrowed.");
            return;
        }

        long currentCount = activeBorrowings.values().stream()
                .filter(uid -> uid.equals(userId))
                .count();
        if (currentCount >= user.getMaxBorrowedBooks()) {
            JOptionPane.showMessageDialog(this, "User reached maximum borrow limit.");
            return;
        }

        // Decorator Pattern: wrap basic borrow service with selected add-ons
        BorrowService service = new BasicBorrowService();
        if (extendPeriodCheck.isSelected()) {
            service = new ExtendedPeriodDecorator(service);
        }
        if (giftWrapCheck.isSelected()) {
            service = new GiftWrapDecorator(service);
        }

        book.setAvailable(false);
        activeBorrowings.put(bookId, userId);

        int totalDays = service.getTotalBorrowDays(book);
        double fee = service.calculateFee(book);
        String summary = String.format("User: %s (%s)\nBook: %s [%s]\nService: %s\nTotal Days: %d\nAdd-on Fee: $%.2f",
                user.getName(), user.getId(), book.getTitle(), book.getId(),
                service.getDescription(book), totalDays, fee);

        logAndDisplay(user.getName() + " borrowed '" + book.getTitle() + "'");
        appendOutput(receiptPrinter.printReceipt(summary));
    }

    private void handleReturn() {
        String bookId = txBookIdField.getText().trim();
        Book book = books.get(bookId);
        if (book == null || book.isAvailable()) {
            JOptionPane.showMessageDialog(this, "Book is not currently borrowed.");
            return;
        }
        try {
            int overdueDays = Integer.parseInt(overdueDaysField.getText().trim());
            double fine = overdueDays > 0 ? overdueDays * 5.0 : 0.0;
            String userId = activeBorrowings.remove(bookId);
            User user = users.get(userId);
            book.setAvailable(true);
            String userName = (user != null) ? user.getName() : userId;
            logAndDisplay(userName + " returned '" + book.getTitle() + "' | Overdue: " + overdueDays + "d | Fine: $" + fine);
            JOptionPane.showMessageDialog(this, "Book returned. Fine: $" + fine);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Overdue days must be a valid integer.");
        }
    }

    private void seedSampleData() {
        Book b1 = BookFactory.createBook("Software Engineering", "B1", "Clean Code", "Robert C. Martin");
        Book b2 = BookFactory.createBook("Artificial Intelligence", "B2", "Artificial Intelligence: A Modern Approach", "Russell & Norvig");
        books.put(b1.getId(), b1);
        books.put(b2.getId(), b2);

        User u1 = UserFactory.createUser("Regular User", "U1", "Mohamed");
        User u2 = UserFactory.createUser("Admin", "U2", "Librarian Admin");
        users.put(u1.getId(), u1);
        users.put(u2.getId(), u2);

        logAndDisplay("Sample data loaded (Books: B1, B2 | Users: U1, U2).");
    }

    private void logAndDisplay(String message) {
        Logger.getInstance().log(message);
        appendOutput(message);
    }

    private void appendOutput(String text) {
        outputArea.append(text + "\n");
    }
}
