import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainMenu extends JFrame implements ActionListener {

    JButton addBook, viewBooks, issueBook, exit;

    public MainMenu() {
        setTitle("Library System");
        setSize(400, 300);
        setLayout(new GridLayout(4,1));

        addBook = new JButton("Add Book");
        viewBooks = new JButton("View Books");
        issueBook = new JButton("Issue Book");
        exit = new JButton("Exit");

        add(addBook);
        add(viewBooks);
        add(issueBook);
        add(exit);

        addBook.addActionListener(this);
        viewBooks.addActionListener(this);
        issueBook.addActionListener(this);
        exit.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==addBook) new AddBook();
        else if(e.getSource()==viewBooks) new ViewBooks();
        else if(e.getSource()==issueBook) new IssueBook();
        else System.exit(0);
    }

    public static void main(String[] args) {
        new MainMenu();
    }
}