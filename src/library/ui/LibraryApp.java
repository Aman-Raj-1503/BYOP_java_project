package library.ui;

import library.model.Book;
import library.util.BookManager;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Main application window for the Personal Library Manager.
 * Uses JTable backed by an ArrayList<Book> via BookTableModel.
 */
public class LibraryApp extends JFrame {

    private final BookManager manager = new BookManager("library_data.csv");
    private BookTableModel tableModel;
    private JTable table;
    private TableRowSorter<BookTableModel> sorter;
    private JTextField searchField;
    private JLabel statsLabel;

    public LibraryApp() {
        super("📚 Personal Library Manager");
        buildUI();
        refreshTable(manager.getAllBooks());
        updateStats();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(820, 520);
        setMinimumSize(new Dimension(640, 400));
        setLocationRelativeTo(null);
    }

    // -------------------------------------------------------------------------
    // UI Construction
    // -------------------------------------------------------------------------

    private void buildUI() {
        setLayout(new BorderLayout(0, 0));

        // --- Top bar ---
        JPanel topBar = new JPanel(new BorderLayout(10, 0));
        topBar.setBorder(BorderFactory.createEmptyBorder(10, 12, 8, 12));

        JLabel title = new JLabel("My Library");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 18f));
        topBar.add(title, BorderLayout.WEST);

        searchField = new JTextField(22);
        searchField.putClientProperty("JTextField.placeholderText", "Search title or author…");
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        searchPanel.add(new JLabel("🔍"));
        searchPanel.add(searchField);
        topBar.add(searchPanel, BorderLayout.EAST);

        searchField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e)  { applyFilter(); }
            public void removeUpdate(DocumentEvent e)  { applyFilter(); }
            public void changedUpdate(DocumentEvent e) { applyFilter(); }
        });

        add(topBar, BorderLayout.NORTH);

        // --- Table ---
        tableModel = new BookTableModel(new ArrayList<>());
        table = new JTable(tableModel);
        table.setRowHeight(26);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getTableHeader().setReorderingAllowed(false);

        // Column widths
        int[] widths = {220, 160, 100, 60, 80};
        for (int i = 0; i < widths.length; i++)
            table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);

        sorter = new TableRowSorter<>(tableModel);
        table.setRowSorter(sorter);

        add(new JScrollPane(table), BorderLayout.CENTER);

        // --- Button toolbar ---
        JButton addBtn    = new JButton("➕ Add");
        JButton editBtn   = new JButton("✏️ Edit");
        JButton deleteBtn = new JButton("🗑 Delete");
        JButton sortTBtn  = new JButton("Sort by Title");
        JButton sortABtn  = new JButton("Sort by Author");

        addBtn.addActionListener(e    -> onAdd());
        editBtn.addActionListener(e   -> onEdit());
        deleteBtn.addActionListener(e -> onDelete());
        sortTBtn.addActionListener(e  -> { manager.sortByTitle(); refreshTable(manager.getAllBooks()); });
        sortABtn.addActionListener(e  -> { manager.sortByAuthor(); refreshTable(manager.getAllBooks()); });

        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        toolbar.add(addBtn); toolbar.add(editBtn); toolbar.add(deleteBtn);
        toolbar.add(new JSeparator(SwingConstants.VERTICAL));
        toolbar.add(sortTBtn); toolbar.add(sortABtn);

        // --- Stats label ---
        statsLabel = new JLabel();
        statsLabel.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));

        JPanel bottomBar = new JPanel(new BorderLayout());
        bottomBar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Color.LIGHT_GRAY));
        bottomBar.add(toolbar, BorderLayout.WEST);
        bottomBar.add(statsLabel, BorderLayout.EAST);
        add(bottomBar, BorderLayout.SOUTH);
    }

    // -------------------------------------------------------------------------
    // Actions
    // -------------------------------------------------------------------------

    private void onAdd() {
        AddEditBookDialog dlg = new AddEditBookDialog(this, "Add Book", null);
        dlg.setVisible(true);
        if (dlg.isConfirmed()) {
            manager.addBook(dlg.getBook());
            refreshTable(manager.getAllBooks());
            updateStats();
        }
    }

    private void onEdit() {
        int viewRow = table.getSelectedRow();
        if (viewRow < 0) { showNoSelection(); return; }
        int modelRow = table.convertRowIndexToModel(viewRow);
        Book existing = manager.getAllBooks().get(modelRow);
        AddEditBookDialog dlg = new AddEditBookDialog(this, "Edit Book", existing);
        dlg.setVisible(true);
        if (dlg.isConfirmed()) {
            manager.updateBook(modelRow, dlg.getBook());
            refreshTable(manager.getAllBooks());
            updateStats();
        }
    }

    private void onDelete() {
        int viewRow = table.getSelectedRow();
        if (viewRow < 0) { showNoSelection(); return; }
        int modelRow = table.convertRowIndexToModel(viewRow);
        Book b = manager.getAllBooks().get(modelRow);
        int confirm = JOptionPane.showConfirmDialog(this,
                "Delete \"" + b.getTitle() + "\"?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            manager.removeBook(modelRow);
            refreshTable(manager.getAllBooks());
            updateStats();
        }
    }

    private void applyFilter() {
        String q = searchField.getText().trim();
        if (q.isEmpty()) {
            refreshTable(manager.getAllBooks());
        } else {
            refreshTable(manager.search(q));
        }
    }

    private void refreshTable(List<Book> books) {
        tableModel.setData(books);
    }

    private void updateStats() {
        long read    = manager.countByStatus("Read");
        long reading = manager.countByStatus("Reading");
        long unread  = manager.countByStatus("Unread");
        statsLabel.setText(String.format("Total: %d  |  Read: %d  |  Reading: %d  |  Unread: %d   ",
                manager.getCount(), read, reading, unread));
    }

    private void showNoSelection() {
        JOptionPane.showMessageDialog(this, "Please select a book first.",
                "No Selection", JOptionPane.INFORMATION_MESSAGE);
    }

    // -------------------------------------------------------------------------
    // Entry point
    // -------------------------------------------------------------------------

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
        catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new LibraryApp().setVisible(true));
    }
}
