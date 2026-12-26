import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.io.*;
import java.util.Scanner;
public class StudentsPanel extends JFrame {

    private JPanel mainPanel;
    private JTable studentTable;
    private JButton addNewButton;
    private JButton deleteButton;
    private JButton editButton;

    public StudentsPanel() {
        setTitle("Student Registration");
        setSize(800, 600);
        setContentPane(mainPanel);

        String[] columnNames = {
                "ID",
                "Name",
                "Age",
                "Email",
                "Phone"
        };


        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        studentTable.setModel(model);
        loadStudents(model);
        deleteButton.addActionListener(e->{
            int row =studentTable.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(mainPanel, "select a student first");
                return;
            }
            model.removeRow(row);
            saveStudents(model);

        });
        addNewButton.addActionListener(e -> {
                    JTextField id = new JTextField();
                    JTextField name = new JTextField();
                    JTextField age = new JTextField();
                    JTextField email = new JTextField();
                    JTextField phone = new JTextField();

                    Object[] form = {"ID:", id, "Name:", name, "Age:", age, "Email:", email, "Phone:", phone};

                    int answer = JOptionPane.showConfirmDialog(mainPanel, form, "Add Student", JOptionPane.OK_CANCEL_OPTION);
                    if (answer == JOptionPane.OK_OPTION) {
                        model.addRow(new Object[]{id.getText(), name.getText(), age.getText(), email.getText(), phone.getText()});
                        saveStudents(model);
                    }
                });
        editButton.addActionListener(e -> {
            int row = studentTable.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(mainPanel, "Select a student first");
                return;
            }

            JTextField name = new JTextField(model.getValueAt(row, 1).toString());
            JTextField age = new JTextField(model.getValueAt(row, 2).toString());
            JTextField email = new JTextField(model.getValueAt(row, 3).toString());
            JTextField phone = new JTextField(model.getValueAt(row, 4).toString());

            Object[] form = {"Name:", name, "Age:", age, "Email:", email, "Phone:", phone};

            int answer = JOptionPane.showConfirmDialog(mainPanel, form, "Edit Student", JOptionPane.OK_CANCEL_OPTION);

            if (answer == JOptionPane.OK_OPTION) {
                model.setValueAt(name.getText(), row, 1);
                model.setValueAt(age.getText(), row, 2);
                model.setValueAt(email.getText(), row, 3);
                model.setValueAt(phone.getText(), row, 4);
            }
            saveStudents(model);

        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void saveStudents(DefaultTableModel model) {
        try (PrintWriter out = new PrintWriter("students.txt", "UTF-8")) {
            for (int i = 0; i < model.getRowCount(); i++) {
                out.println(model.getValueAt(i, 0) + ";" + model.getValueAt(i, 1) + ";"
                        + model.getValueAt(i, 2) + ";" + model.getValueAt(i, 3) + ";"
                        + model.getValueAt(i, 4));
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(mainPanel, "Could not save the file");
        }
    }

    private void loadStudents(DefaultTableModel model) {
        File file = new File("students.txt");
        if (!file.exists()) {
            return;
        }
        try (Scanner in = new Scanner(file, "UTF-8")) {
            while (in.hasNextLine()) {
                model.addRow(in.nextLine().split(";", -1));
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(mainPanel, "Could not read the file");
        }
    }
}
