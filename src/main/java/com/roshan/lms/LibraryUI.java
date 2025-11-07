package com.roshan.lms;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class LibraryUI extends JFrame {

    private final DefaultTableModel model;
    private final JTable table;
    private final JTextField idField;
    private final JTextField nameField;
    private final BookDAO dao = new BookDAO();

    public LibraryUI() {
        setTitle("Library Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 480); // polished a bit
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10,10));

        // Table (ID, Book Name, Status)
        model = new DefaultTableModel(new Object[]{"ID", "Book Name", "Status"}, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(model);
        table.setRowHeight(24);
        table.setFillsViewportHeight(true);
        table.getTableHeader().setReorderingAllowed(false);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Bottom controls with nicer spacing
        JPanel bottom = new JPanel(new GridBagLayout());
        bottom.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(6,6,6,6);
        gc.gridy = 0; gc.anchor = GridBagConstraints.WEST;

        gc.gridx = 0; bottom.add(new JLabel("Book ID:"), gc);
        idField = new JTextField(10);
        gc.gridx = 1; bottom.add(idField, gc);

        gc.gridx = 2; bottom.add(new JLabel("Book Name:"), gc);
        nameField = new JTextField(18);
        gc.gridx = 3; bottom.add(nameField, gc);

        JButton addBtn = new JButton("Add");
        JButton issueBtn = new JButton("Issue");
        JButton returnBtn = new JButton("Return");

        gc.gridx = 4; bottom.add(addBtn, gc);
        gc.gridx = 5; bottom.add(issueBtn, gc);
        gc.gridx = 6; bottom.add(returnBtn, gc);

        add(bottom, BorderLayout.SOUTH);

        // Actions
        addBtn.addActionListener(e -> onAdd());
        issueBtn.addActionListener(e -> onIssue());
        returnBtn.addActionListener(e -> onReturn());

        refreshTable();
    }

    private void onAdd() {
        String idTxt = idField.getText().trim();
        String name = nameField.getText().trim();
        if (idTxt.isEmpty() || name.isEmpty()) {
            showMsg("Please enter both Book ID and Book Name.");
            return;
        }
        try {
            int id = Integer.parseInt(idTxt);
            boolean ok = dao.addBook(id, name);
            if (ok) {
                showMsg("Book added.");
                nameField.setText("");
                refreshTable();
            }
        } catch (NumberFormatException ex) {
            showMsg("Book ID must be a number.");
        } catch (RuntimeException ex) {
            showMsg("Add failed: " + ex.getMessage());
        }
    }

    private void onIssue() {
        String idTxt = idField.getText().trim();
        if (idTxt.isEmpty()) { showMsg("Enter Book ID to issue."); return; }
        try {
            int id = Integer.parseInt(idTxt);
            if (dao.issueBook(id)) {
                showMsg("Book issued.");
                refreshTable();
            } else {
                showMsg("Cannot issue. Maybe already issued or ID not found.");
            }
        } catch (NumberFormatException ex) {
            showMsg("Book ID must be a number.");
        }
    }

    private void onReturn() {
        String idTxt = idField.getText().trim();
        if (idTxt.isEmpty()) { showMsg("Enter Book ID to return."); return; }
        try {
            int id = Integer.parseInt(idTxt);
            if (dao.returnBook(id)) {
                showMsg("Book returned.");
                refreshTable();
            } else {
                showMsg("Cannot return. Maybe not issued or ID not found.");
            }
        } catch (NumberFormatException ex) {
            showMsg("Book ID must be a number.");
        }
    }

    private void refreshTable() {
        List<Book> books = dao.findAll();
        model.setRowCount(0);
        for (Book b : books) {
            model.addRow(new Object[]{b.getId(), b.getName(), b.getStatus()});
        }
    }

    private void showMsg(String s) {
        JOptionPane.showMessageDialog(this, s);
    }
}
