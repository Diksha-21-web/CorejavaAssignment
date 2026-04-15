import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class IssueBook extends JFrame implements ActionListener {

    JTextField book, student;
    JButton issue;

    public IssueBook() {

        setLayout(new GridLayout(3,2));

        add(new JLabel("Book Title"));
        book = new JTextField();
        add(book);

        add(new JLabel("Student Name"));
        student = new JTextField();
        add(student);

        issue = new JButton("Issue");
        add(issue);

        issue.addActionListener(this);

        setSize(300,200);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement pst = con.prepareStatement(
                "INSERT INTO issue_books(book_title, student_name, issue_date) VALUES(?,?,CURDATE())"
            );

            pst.setString(1, book.getText());
            pst.setString(2, student.getText());

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Book Issued!");

        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }
}