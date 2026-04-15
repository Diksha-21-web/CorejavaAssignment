import javax.swing.*;
import javax.swing.table.*;
import java.sql.*;

public class ViewBooks extends JFrame {

    public ViewBooks() {

        DefaultTableModel model = new DefaultTableModel();
        JTable table = new JTable(model);

        model.addColumn("ID");
        model.addColumn("Title");
        model.addColumn("Author");
        model.addColumn("Qty");

        try {
            Connection con = DBConnection.getConnection();
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM books");

            while(rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt(1),
                    rs.getString(2),
                    rs.getString(3),
                    rs.getInt(4)
                });
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        add(new JScrollPane(table));
        setSize(400,300);
        setVisible(true);
    }
}