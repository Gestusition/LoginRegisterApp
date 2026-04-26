import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
 
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.DefaultTableModel;
 
public class ListPage extends JFrame{
 
    public ListPage(LoginPage lp) {
    	setLayout(new BorderLayout());
        JTable table = new JTable();
        String readLine = null;
        String[] columnNames = {"ID", "Name", "Surname"};
        try {
            FileReader reader = new FileReader("students.txt");
            BufferedReader bufReader = new BufferedReader(reader);//Need to close this
                             
            DefaultTableModel model = new DefaultTableModel(null, columnNames);
            Object[] lines = bufReader.lines().toArray();

            for (int i = 0; i < lines.length; i++) {
                String[] row = lines[i].toString().split(",");
                model.addRow(row);
            }
            table.setModel(model);
 
        } catch(IOException ex) {
        	
        }
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        add(new JScrollPane(table));
        setTitle("File to JTable");
        pack();
        setVisible(true);
        setLocationRelativeTo(null);
    }
 
}