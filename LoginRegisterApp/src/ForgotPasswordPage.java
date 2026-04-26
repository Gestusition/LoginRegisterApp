import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ForgotPasswordPage extends JFrame{
	private JLabel lblUserName;
	private JLabel lblGuvenlikSrs;
	private JTextField tfUserName;
	private JTextField tfGuvenlikCevap;
	private JPanel topPanel;
	private JPanel bottomPanel;
	private JButton btnSubmit;
	private JButton btnBackToLogin;
	private GridLayout frameGridLayout;
	private GridLayout topPanelGridLayout;
	private FlowLayout bottomPanelFlowLayout;
	public ForgotPasswordPage(LoginPage lp) {
		Container cp = getContentPane();
		frameGridLayout = new GridLayout(2, 1, 3, 3);
		cp.setLayout(frameGridLayout);
		
		topPanel = new JPanel();
		topPanelGridLayout = new GridLayout(2, 2, 3, 3);
		topPanel.setLayout(topPanelGridLayout);
		
		lblUserName = new JLabel("User Name:");
		topPanel.add(lblUserName);
		tfUserName = new JTextField();
		topPanel.add(tfUserName);
		
		lblGuvenlikSrs = new JLabel("Name of the teacher:");
		topPanel.add(lblGuvenlikSrs);
		tfGuvenlikCevap = new JTextField();
		topPanel.add(tfGuvenlikCevap);
		
		cp.add(topPanel);
		
		bottomPanel = new JPanel();
		bottomPanelFlowLayout = new FlowLayout(FlowLayout.CENTER);
		bottomPanel.setLayout(bottomPanelFlowLayout);
			        	 		
		btnSubmit = new JButton("Submit");
		btnSubmit.addActionListener(new ActionListener() {
	         @Override
	         public void actionPerformed(ActionEvent evt) {
	        	 BufferedReader br = null;
	             FileReader fr = null;
        		 boolean found = false;
	             try {
	            	 fr = new FileReader("users.txt");
	        		 br = new BufferedReader(fr);
	        		 String line;
	        		 String[] strArray;
	        		 while ((line = br.readLine()) != null) {
	        				 strArray = line.split(",");
	        				 if((strArray[3].equals(tfUserName.getText().trim())) && (strArray[5].equals(tfGuvenlikCevap.getText().trim()))){
	        					 found = true;
	        					 JOptionPane.showMessageDialog((Component)evt.getSource(), "Password: " + strArray[4]);
	        					 break;
	        				 }
	        		 }
	        		 if(found == false)
	        			 JOptionPane.showMessageDialog((Component)evt.getSource(), "There is not such a user...");
	        		 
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
	         }
	      });
		bottomPanel.add(btnSubmit);
		
		btnBackToLogin = new JButton("Back to Login");
		btnBackToLogin.addActionListener(new ActionListener() {
			@Override
	         public void actionPerformed(ActionEvent evt) {
				dispose(); 
                lp.setLocationRelativeTo(null);
        	    lp.setVisible(true); 
			}
		});
		bottomPanel.add(btnBackToLogin);
		cp.add(bottomPanel);
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  // Exit program if close-window button clicked
	    setTitle("Register Page"); // "super" JFrame sets title
	    setSize(300, 250);         // "super" JFrame sets initial size
	    setLocationRelativeTo(null);
	    setVisible(true);          // "super" JFrame shows
	}

}
