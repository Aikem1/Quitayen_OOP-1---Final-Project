package com.library.ui;

import com.library.model.Book;
import com.library.model.Borrowable;
import com.library.model.LibraryItem;
import com.library.service.Library;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.util.ArrayList;

public class MainFrame extends JFrame {
    private Library library = new Library();

    private JTextField titleField;
    private JTextField authorField;
    private JTextField yearField;
    private JComboBox<String> genreBox;
    private JTextField searchField;

    private DefaultTableModel tableModel;
    private JTable table;

    public MainFrame(){
        setTitle("Library Manager");
        setSize(850,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        setupMenuBar();
        setupTopPanel();
        setupTable();
        setupBottomPanel();

        refreshTable(library.getAll());
    }

    private void setupMenuBar(){
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");

        JMenuItem saveItem = new JMenuItem("Save");
        JMenuItem loadItem = new JMenuItem("Load");
        JMenuItem exitItem = new JMenuItem("Exit");

        saveItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveLibrary();
            }
        });

        loadItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadLibrary();
            }
        });

        exitItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        fileMenu.add(saveItem);
        fileMenu.add(loadItem);
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);
    }

    private void setupTopPanel(){
        JPanel topPanel = new JPanel(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(2, 4, 5, 5));
        titleField = new JTextField();
        authorField = new JTextField();
        yearField = new JTextField();
        String[] genres = {"Fiction", "Non-Fiction", "Science", "History", "Fantasy"};
        genreBox = new JComboBox<>(genres);

        formPanel.add(new JLabel("Title: "));
        formPanel.add(titleField);
        formPanel.add(new JLabel("Author: "));
        formPanel.add(authorField);
        formPanel.add(new JLabel("Year: "));
        formPanel.add(yearField);
        formPanel.add(new JLabel("Genre: "));
        formPanel.add(genreBox);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchField = new JTextField(15);
        JButton searchButton = new JButton("Search");
        JButton clearButton = new JButton("Clear");

        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ArrayList<LibraryItem> found = library.search(searchField.getText());
                refreshTable(found);
            }
        });

        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e)  {
                searchField.setText("");
                refreshTable(library.getAll());
            }
        });

        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(clearButton);

        topPanel.add(formPanel, BorderLayout.NORTH);
        topPanel.add(searchPanel, BorderLayout.SOUTH);
        add(topPanel, BorderLayout.NORTH);
    }

    private void setupTable(){
        String[] columnNames = {"Title", "Author", "Year", "Genre", "Status", "ID"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setAutoCreateRowSorter(true);

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2){
                    LibraryItem item = getSelectedItem();
                    if (item != null){
                        JOptionPane.showMessageDialog(
                                MainFrame.this,
                                item.getDetails(),
                                "Details",
                                JOptionPane.INFORMATION_MESSAGE
                        );
                    }
                }
            }
        });

        JScrollPane scrollPane
                 = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void setupBottomPanel(){
        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton addButton = new JButton("Add");
        JButton editButton = new JButton("Edit");
        JButton deleteButton = new JButton("Delete");
        JButton borrowReturnButton = new JButton("Borrow/Return");

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addBook();
            }
        });

        editButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editSelectedBook();
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteSelectedItem();
            }
        });

        borrowReturnButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                toggleBorrowStatus();
            }
        });

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(borrowReturnButton);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void addBook() {
        String title = titleField.getText().trim();
        String author = authorField.getText().trim();
        String yearText = yearField.getText().trim();
        String genre = (String) genreBox.getSelectedItem();

        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Title cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (author.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Author cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int year;
        try {
            year = Integer.parseInt(yearText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Year must be a whole number.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            Book newBook = new Book(library.getNewId(), title, year, author, genre);
            library.add(newBook);
            refreshTable(library.getAll());
            clearForm();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validation Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editSelectedBook() {
        LibraryItem selected = getSelectedItem();
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Select a row to edit first.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!(selected instanceof Book)) {
            JOptionPane.showMessageDialog(this, "Only books can be edited here.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        Book book = (Book) selected;
        String newTitle = JOptionPane.showInputDialog(this, "Title:", book.getTitle());
        if (newTitle == null) {
            return;
        }

        String newAuthor = JOptionPane.showInputDialog(this, "Author:", book.getAuthor());
        if (newAuthor == null) {
            return;
        }

        String newYearText = JOptionPane.showInputDialog(this, "Year:", String.valueOf(book.getYear()));
        if (newYearText == null) {
            return;
        }

        String newGenre = (String) JOptionPane.showInputDialog(
                this,
                "Genre:",
                "Edit Genre",
                JOptionPane.PLAIN_MESSAGE,
                null,
                new String[]{"Fiction", "Non-Fiction", "Science", "History", "Fantasy"},
                book.getGenre()
        );
        if (newGenre == null) {
            return;
        }

        if (newTitle.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Title cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (newAuthor.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Author cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int newYear;
        try {
            newYear = Integer.parseInt(newYearText.trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Year must be a whole number.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            book.setTitle(newTitle.trim());
            book.setAuthor(newAuthor.trim());
            book.setYear(newYear);
            book.setGenre(newGenre);
            library.update(book);
            refreshTable(library.getAll());
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validation Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteSelectedItem() {
        LibraryItem selected = getSelectedItem();
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Select a row to delete first.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete \"" + selected.getTitle() + "\"?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            library.remove(selected.getId());
            refreshTable(library.getAll());
        }
    }

    private void toggleBorrowStatus() {
        LibraryItem selected = getSelectedItem();
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Select an item first.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!(selected instanceof Borrowable)) {
            JOptionPane.showMessageDialog(this, "This item cannot be borrowed.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        Borrowable borrowable = (Borrowable) selected;
        try {
            if (!borrowable.isBorrowed()) {
                String borrowerName = JOptionPane.showInputDialog(this, "Enter borrower's name:");
                if (borrowerName == null) {
                    return;
                }
                borrowable.borrow(borrowerName);
            } else {
                borrowable.returnItem();
            }
            refreshTable(library.getAll());
        } catch (IllegalArgumentException | IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void saveLibrary() {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            try {
                library.saveToFile(file);
                JOptionPane.showMessageDialog(this, "Saved successfully.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Could not save file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void loadLibrary() {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            try {
                library.loadFromFile(file);
                refreshTable(library.getAll());
                JOptionPane.showMessageDialog(this, "Loaded successfully.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Could not load file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private LibraryItem getSelectedItem() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            return null;
        }
        int modelRow = table.convertRowIndexToModel(selectedRow);
        int id = Integer.parseInt(tableModel.getValueAt(modelRow, 5).toString());
        return library.getById(id);
    }

    private void refreshTable(ArrayList<LibraryItem> list) {
        tableModel.setRowCount(0);
        for (int i = 0; i < list.size(); i++) {
            LibraryItem item = list.get(i);
            String author = "-";
            String genre = "-";
            String status = "Available";

            if (item instanceof Book) {
                Book book = (Book) item;
                author = book.getAuthor();
                genre = book.getGenre();
            }

            if (item instanceof Borrowable) {
                Borrowable b = (Borrowable) item;
                if (b.isBorrowed()) {
                    status = "Borrowed";
                }
            }

            Object[] row = {
                    item.getTitle(),
                    author,
                    item.getYear(),
                    genre,
                    status,
                    item.getId()
            };
            tableModel.addRow(row);
        }
    }

    private void clearForm() {
        titleField.setText("");
        authorField.setText("");
        yearField.setText("");
        genreBox.setSelectedIndex(0);
    }
}