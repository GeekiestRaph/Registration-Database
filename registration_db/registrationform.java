import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class RegistrationForm extends JFrame {

    private JTextField txtName, txtAddress, txtContact;
    private JRadioButton rbMale, rbFemale;
    private JTable table;
    private DefaultTableModel model;

    public RegistrationForm() {

        setTitle("Registration Form");
        setSize(800, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        // LEFT PANEL = FORM
        JPanel panelLeft = new JPanel();
        panelLeft.setLayout(new GridLayout(6, 2, 10, 10));

        panelLeft.setBorder(BorderFactory.createTitledBorder("Registration Form"));

        panelLeft.add(new JLabel("Name:"));
        txtName = new JTextField();
        panelLeft.add(txtName);

        panelLeft.add(new JLabel("Gender:"));
        JPanel genderPanel = new JPanel();

        rbMale = new JRadioButton("Male");
        rbFemale = new JRadioButton("Female");

        ButtonGroup bg = new ButtonGroup();
        bg.add(rbMale);
        bg.add(rbFemale);

        genderPanel.add(rbMale);
        genderPanel.add(rbFemale);

        panelLeft.add(genderPanel);

        panelLeft.add(new JLabel("Address:"));
        txtAddress = new JTextField();
        panelLeft.add(txtAddress);

        panelLeft.add(new JLabel("Contact:"));
        txtContact = new JTextField();
        panelLeft.add(txtContact);

        JButton btnRegister = new JButton("Register");
        JButton btnExit = new JButton("Exit");

        panelLeft.add(btnRegister);
        panelLeft.add(btnExit);

        // RIGHT PANEL = TABLE
        String[] columnNames = {"ID", "Name", "Gender", "Address", "Contact"};

        model = new DefaultTableModel(columnNames, 0);
        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Registered Users"));

        // ADD PANELS
        add(panelLeft, BorderLayout.WEST);
        add(scrollPane, BorderLayout.CENTER);

        // LOAD DATA
        loadData();

        // REGISTER BUTTON
        btnRegister.addActionListener(e -> registerStudent());

        // EXIT BUTTON
        btnExit.addActionListener(e -> System.exit(0));
    }

    private void registerStudent() {

        String name = txtName.getText();
        String gender = rbMale.isSelected() ? "Male" : (rbFemale.isSelected() ? "Female" : "");
        String address = txtAddress.getText();
        String contact = txtContact.getText();

        if(name.isEmpty() || gender.isEmpty() || address.isEmpty() || contact.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        Student student = new Student(name, gender, address, contact);

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO students(name, gender, address, contact) VALUES (?,?,?,?)";
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, student.getName());
            pst.setString(2, student.getGender());
            pst.setString(3, student.getAddress());
            pst.setString(4, student.getContact());

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Student Registered Successfully!");

            clearFields();

            model.setRowCount(0); // Clear table
            loadData(); // Reload

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    private void loadData() {

        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM students";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while(rs.next()) {
                Object[] row = {
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("gender"),
                        rs.getString("address"),
                        rs.getString("contact")
                };
                model.addRow(row);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void clearFields() {
        txtName.setText("");
        txtAddress.setText("");
        txtContact.setText("");
        rbMale.setSelected(false);
        rbFemale.setSelected(false);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RegistrationForm().setVisible(true));
    }
}
