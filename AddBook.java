import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AddBook extends JFrame implements ActionListener {

    JTextField title, author, qty;
    JButton addBtn;

    public AddBook() {
        setLayout(new GridLayout(4,2));

        add(new JLabel("Title"));
        title = new JTextField();
        add(title);

        add(new JLabel("Author"));
        author = new JTextField();
        add(author);

        add(new JLabel("Quantity"));
        qty = new JTextField();
        add(qty);

        addBtn = new JButton("Add");
        add(addBtn);

        addBtn.addActionListener(this);

        setSize(300,200);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            Connection con = DBConnection.getConnection();

            if(con == null){
                JOptionPane.showMessageDialog(this, "Database Not Connected!");
                return;
            }

            PreparedStatement pst = con.prepareStatement(
                "INSERT INTO books(title, author, quantity) VALUES(?,?,?)"
            );

            pst.setString(1, title.getText());
            pst.setString(2, author.getText());
            pst.setInt(3, Integer.parseInt(qty.getText()));

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Book Added!");

        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, ex.toString());
            ex.printStackTrace();
        }
    }
}