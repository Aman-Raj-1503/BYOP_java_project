package library.ui;

import library.model.Book;
import library.util.BookManager;

import javax.swing.table.AbstractTableModel;
import java.util.List;

/**
 * Swing TableModel that feeds book data into the JTable.
 */
public class BookTableModel extends AbstractTableModel {
    private static final String[] COLUMNS = {"Title", "Author", "Genre", "Year", "Status"};
    private List<Book> data;

    public BookTableModel(List<Book> data) {
        this.data = data;
    }

    public void setData(List<Book> data) {
        this.data = data;
        fireTableDataChanged();
    }

    @Override public int getRowCount()    { return data.size(); }
    @Override public int getColumnCount() { return COLUMNS.length; }
    @Override public String getColumnName(int col) { return COLUMNS[col]; }

    @Override
    public Object getValueAt(int row, int col) {
        Book b = data.get(row);
        return switch (col) {
            case 0 -> b.getTitle();
            case 1 -> b.getAuthor();
            case 2 -> b.getGenre();
            case 3 -> b.getYear();
            case 4 -> b.getStatus();
            default -> "";
        };
    }

    @Override public Class<?> getColumnClass(int col) {
        return col == 3 ? Integer.class : String.class;
    }
}
