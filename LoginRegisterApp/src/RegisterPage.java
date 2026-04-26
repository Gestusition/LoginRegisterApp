import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class RegisterPage extends JFrame{
	private JLabel lblName;
	private JLabel lblSurname;
	private JLabel lblUserName;
	private JLabel lblPassword;
	private JTextField tfName;
	private JTextField tfSurName;
	private JTextField tfUserName;
	private JPasswordField pfPassword;
	private JLabel lblGuvenlikSrs;
	private JTextField tfGuvenlikCvp;
	private JPanel topPanel;
	private JPanel bottomPanel;
	private JButton btnRegister;
	private GridLayout frameGridLayout;
	private GridLayout topPanelGridLayout;
	private FlowLayout bottomPanelFlowLayout;
	public RegisterPage(LoginPage lp) {
		Container cp = getContentPane();
		frameGridLayout = new GridLayout(2, 1, 3, 3);
		cp.setLayout(frameGridLayout);
		
		topPanel = new JPanel();
		topPanelGridLayout = new GridLayout(5, 2, 3, 3);
		topPanel.setLayout(topPanelGridLayout);
		
		lblName = new JLabel("Name:");
		topPanel.add(lblName);
		tfName = new JTextField();
		topPanel.add(tfName);
		
		lblSurname = new JLabel("Surname:");
		topPanel.add(lblSurname);
		tfSurName = new JTextField();
		topPanel.add(tfSurName);
		
		
		lblUserName = new JLabel("User Name:");
		topPanel.add(lblUserName);
		tfUserName = new JTextField();
		topPanel.add(tfUserName);
		
		lblPassword = new JLabel("Password:");
		topPanel.add(lblPassword);
		pfPassword = new JPasswordField();
		pfPassword.setEchoChar('*');
		topPanel.add(pfPassword);
		
		
		lblGuvenlikSrs = new JLabel("Name of the teacher:");
		topPanel.add(lblGuvenlikSrs);
		tfGuvenlikCvp = new JTextField();
		topPanel.add(tfGuvenlikCvp);
		
		cp.add(topPanel);
		
		bottomPanel = new JPanel();
		bottomPanelFlowLayout = new FlowLayout(FlowLayout.CENTER);
		bottomPanel.setLayout(bottomPanelFlowLayout);
			        	 		
		btnRegister = new JButton("Register");
		btnRegister.addActionListener(new ActionListener() {
	         @Override
	         public void actionPerformed(ActionEvent evt) {
	        	 BufferedReader br = null;
	             FileReader fr = null;
	             int tempId = 0;
        		 boolean found = false;
	             try {
	            	 fr = new FileReader("users.txt");
	        		 br = new BufferedReader(fr);
	        		 String line;
	        		 String[] strArray;
	        		 
	        		 while((line = br.readLine()) != null) {
	        				 strArray = line.split(",");
	        				 tempId = Integer.parseInt(strArray[0]);
	        				 if((strArray[3].equals(tfUserName.getText().trim()))) {
	        					 found = true;
	        					 System.out.println("This user name already exists...");
	        					 break;
	        				 }
	        		 }
	        		 
	        	} catch (IOException e) {
	        			// TODO Auto-generated catch block
	        		 System.out.println("File readin error occurred...");
	        	}
	            finally {
	            	 if(fr != null) {
	            		 try {
	            			 fr.close();
	            		 }
	            		 catch(IOException exp){
	            			 System.out.println("Read operation successful however close unsuccessful...");
	            		 }
	            	 }
	             }
	        	 
	        	 if(found == false) {
	        		 FileWriter fWriter = null;
		             try {
		            	 tempId++;
		            	 String temp = tempId + "," + tfName.getText().trim() + "," + tfSurName.getText().trim() + "," + tfUserName.getText().trim() + "," + pfPassword.getText().trim() + "," + tfGuvenlikCvp.getText().trim() + "\r\n";	            	
		            	 fWriter = new FileWriter("users.txt", true);
		            	 fWriter.write(temp);
		                 System.out.println("Register operation successful...");
		                 dispose(); 
		                 lp.setLocationRelativeTo(null);
		         	     lp.setVisible(true); 
		             }
		             catch (IOException exp) {
		                 System.out.println("Register operation unsuccessful...");
		             }
		             finally {
		            	 if(fWriter != null) {
		            		 try {
		            			 fWriter.close();
		            		 }
		            		 catch(IOException exp){
		            			 System.out.println("Close unsuccessful...");
		            		 }
		            	 }
		             }
	        	 }
	         }
	      });
		bottomPanel.add(btnRegister);
		cp.add(bottomPanel);
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  // Exit program if close-window button clicked
	    setTitle("Register Page"); // "super" JFrame sets title
	    setSize(300, 250);         // "super" JFrame sets initial size
	    setLocationRelativeTo(null);
	    setVisible(true);          // "super" JFrame shows
	}
}
