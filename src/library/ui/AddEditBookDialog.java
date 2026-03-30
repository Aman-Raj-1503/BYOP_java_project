package library.ui;

import library.model.Book;

import javax.swing.*;
import java.awt.*;

/**
 * Modal dialog for adding a new book or editing an existing one.
 */
public class AddEditBookDialog extends JDialog {
    private final JTextField titleField  = new JTextField(20);
    private final JTextField authorField = new JTextField(20);
    private final JTextField genreField  = new JTextField(20);
    private final JTextField yearField   = new JTextField(6);
    private final JComboBox<String> statusBox =
            new JComboBox<>(new String[]{"Unread", "Reading", "Read"});

    private boolean confirmed = false;

    public AddEditBookDialog(Frame parent, String dialogTitle, Book existing) {
        super(parent, dialogTitle, true);
        buildUI();
        if (existing != null) prefill(existing);
        pack();
        setLocationRelativeTo(parent);
    }

    private void buildUI() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(12, 16, 8, 16));
        GridBagConstraints lc = new GridBagConstraints();
        lc.anchor = GridBagConstraints.WEST;
        lc.insets = new Insets(4, 4, 4, 8);
        GridBagConstraints fc = new GridBagConstraints();
        fc.fill = GridBagConstraints.HORIZONTAL;
        fc.weightx = 1;
        fc.insets = new Insets(4, 0, 4, 4);

        String[] labels  = {"Title *", "Author *", "Genre", "Year *", "Status"};
        JComponent[] fields = {titleField, authorField, genreField, yearField, statusBox};

        for (int i = 0; i < labels.length; i++) {
            lc.gridy = fc.gridy = i;
            lc.gridx = 0; form.add(new JLabel(labels[i]), lc);
            fc.gridx = 1; form.add(fields[i], fc);
        }

        JButton okBtn = new JButton("Save");
        JButton cancelBtn = new JButton("Cancel");
        okBtn.addActionListener(e -> onSave());
        cancelBtn.addActionListener(e -> dispose());

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        btnPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 8));
        btnPanel.add(cancelBtn);
        btnPanel.add(okBtn);

        getRootPane().setDefaultButton(okBtn);
        setLayout(new BorderLayout());
        add(form, BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);
    }

    private void prefill(Book b) {
        titleField.setText(b.getTitle());
        authorField.setText(b.getAuthor());
        genreField.setText(b.getGenre());
        yearField.setText(String.valueOf(b.getYear()));
        statusBox.setSelectedItem(b.getStatus());
    }

    private void onSave() {
        if (titleField.getText().trim().isEmpty() ||
            authorField.getText().trim().isEmpty() ||
            yearField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Title, Author, and Year are required.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            Integer.parseInt(yearField.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Year must be a number.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }
        confirmed = true;
        dispose();
    }

    public boolean isConfirmed() { return confirmed; }

    public Book getBook() {
        return new Book(
            titleField.getText().trim(),
            authorField.getText().trim(),
            genreField.getText().trim().isEmpty() ? "Unknown" : genreField.getText().trim(),
            Integer.parseInt(yearField.getText().trim()),
            (String) statusBox.getSelectedItem()
        );
    }
}
