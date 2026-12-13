package com.example.helpdesk;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class Main extends JFrame {
    private final TicketDAO dao = new TicketDAO();
    private final DefaultTableModel model = new DefaultTableModel(
        new String[]{"ID","Requester","Subject","Category","Priority","Status","Created"}, 0) {
        public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);
    private final JTextField requester = new JTextField(12), subject = new JTextField(14);
    private final JTextField category = new JTextField(10), search = new JTextField(12);
    private final JComboBox<String> priority = new JComboBox<>(new String[]{"Low","Medium","High"});
    private final JComboBox<String> status = new JComboBox<>(new String[]{"Open","In Progress","Resolved"});
    private final JTextArea description = new JTextArea(3, 28);

    public Main() {
        super("Helpdesk Management System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(950, 600);
        setLocationRelativeTo(null);
        JPanel form = new JPanel(new GridLayout(0, 2, 8, 6));
        form.setBorder(BorderFactory.createTitledBorder("Create Ticket"));
        form.add(new JLabel("Requester")); form.add(requester);
        form.add(new JLabel("Subject")); form.add(subject);
        form.add(new JLabel("Category")); form.add(category);
        form.add(new JLabel("Priority")); form.add(priority);
        form.add(new JLabel("Description")); form.add(new JScrollPane(description));
        JButton add = new JButton("Create Ticket");
        add.addActionListener(e -> createTicket());
        form.add(new JLabel("")); form.add(add);

        JButton find = new JButton("Search");
        find.addActionListener(e -> loadTickets());
        JButton update = new JButton("Update Selected Status");
        update.addActionListener(e -> updateStatus());
        JPanel actions = new JPanel();
        actions.add(new JLabel("Search requester/subject:")); actions.add(search);
        actions.add(find); actions.add(status); actions.add(update);

        add(form, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(actions, BorderLayout.SOUTH);
        loadTickets();
    }

    private void createTicket() {
        if (requester.getText().isBlank() || subject.getText().isBlank() ||
            category.getText().isBlank() || description.getText().isBlank()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields."); return;
        }
        try {
            dao.create(new Ticket(0, requester.getText().trim(), subject.getText().trim(),
                category.getText().trim(), (String)priority.getSelectedItem(),
                description.getText().trim(), "Open", null));
            requester.setText(""); subject.setText(""); category.setText(""); description.setText("");
            loadTickets();
            JOptionPane.showMessageDialog(this, "Ticket created successfully.");
        } catch (SQLException ex) { showError(ex); }
    }

    private void loadTickets() {
        try {
            model.setRowCount(0);
            List<Ticket> tickets = dao.find(search.getText().trim());
            for (Ticket t : tickets) model.addRow(new Object[]{t.id,t.requester,t.subject,t.category,t.priority,t.status,t.createdAt});
        } catch (SQLException ex) { showError(ex); }
    }

    private void updateStatus() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Select a ticket first."); return; }
        try {
            dao.updateStatus((int)model.getValueAt(row, 0), (String)status.getSelectedItem());
            loadTickets();
        } catch (SQLException ex) { showError(ex); }
    }

    private void showError(Exception ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
