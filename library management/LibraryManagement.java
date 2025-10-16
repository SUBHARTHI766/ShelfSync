import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class Book {
    String title, author, isbn;
    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }
}

public class LibraryManagement extends JFrame {
    private ArrayList<Book> books = new ArrayList<>();
    private DefaultTableModel tableModel;
    private JTable table;

    private JTextField titleField, authorField, isbnField, searchField;

    public LibraryManagement() {
        setTitle("Library Management System");
        setSize(600, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        inputPanel.add(new JLabel("Title:"));
        titleField = new JTextField();
        inputPanel.add(titleField);

        inputPanel.add(new JLabel("Author:"));
        authorField = new JTextField();
        inputPanel.add(authorField);

        inputPanel.add(new JLabel("ISBN:"));
        isbnField = new JTextField();
        inputPanel.add(isbnField);

        JButton addButton = new JButton("Add Book");
        inputPanel.add(addButton);

        JButton removeButton = new JButton("Remove Selected");
        inputPanel.add(removeButton);

        add(inputPanel, BorderLayout.NORTH);

        String[] columns = {"Title", "Author", "ISBN"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);

        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel searchPanel = new JPanel(new BorderLayout());
        searchField = new JTextField();
        JButton searchButton = new JButton("Search");

        searchPanel.add(new JLabel("Search by Title or Author: "), BorderLayout.WEST);
        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(searchButton, BorderLayout.EAST);

        add(searchPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addBook());
        removeButton.addActionListener(e -> removeSelectedBook());
        searchButton.addActionListener(e -> searchBooks());
    }

    private void addBook() {
        String title = titleField.getText().trim();
        String author = authorField.getText().trim();
        String isbn = isbnField.getText().trim();

        if (title.isEmpty() || author.isEmpty() || isbn.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter all fields.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Book book = new Book(title, author, isbn);
        books.add(book);

        tableModel.addRow(new Object[]{book.title, book.author, book.isbn});

        titleField.setText("");
        authorField.setText("");
        isbnField.setText("");
    }

    private void removeSelectedBook() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            books.remove(selectedRow);
            tableModel.removeRow(selectedRow);
        } else {
            JOptionPane.showMessageDialog(this, "Select a row to remove.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void searchBooks() {
        String query = searchField.getText().trim().toLowerCase();
        tableModel.setRowCount(0); // clear existing rows

        for (Book book : books) {
            if (book.title.toLowerCase().contains(query) || book.author.toLowerCase().contains(query)) {
                tableModel.addRow(new Object[]{book.title, book.author, book.isbn});
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LibraryManagement().setVisible(true);
        });
    }
}
