import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class LoginPage extends JFrame {
	private JLabel lblUserName;
	private JLabel lblPassword;
	private JTextField tfUserName;
	private JPasswordField pfPassword;
	private JPanel topPanel;
	private JPanel bottomPanel;
	private JButton btnLogin;
	private JButton btnRegister;
	private JButton btnForgotPassword;
	private GridLayout frameGridLayout;
	private GridLayout topPanelGridLayout;
	private FlowLayout bottomPanelFlowLayout;

	public LoginPage() {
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
		lblPassword = new JLabel("Password:");
		topPanel.add(lblPassword);
		pfPassword = new JPasswordField();
		pfPassword.setEchoChar('*');
		topPanel.add(pfPassword);
		cp.add(topPanel);

		bottomPanel = new JPanel();
		bottomPanelFlowLayout = new FlowLayout(FlowLayout.CENTER, 3, 3);
		bottomPanel.setLayout(bottomPanelFlowLayout);
		btnLogin = new JButton("Login");
		BtnLoginActionListener myLgn = new BtnLoginActionListener(this);
		btnLogin.addActionListener(myLgn);
		bottomPanel.add(btnLogin);

		btnRegister = new JButton("Register");
		BtnRegisterListener myListener = new BtnRegisterListener(this);
		btnRegister.addActionListener(myListener);
		bottomPanel.add(btnRegister);

		btnForgotPassword = new JButton("Forgot Password");
		BtnForgotPasswordListener myListener2 = new BtnForgotPasswordListener(this);
		btnForgotPassword.addActionListener(myListener2);
		bottomPanel.add(btnForgotPassword);

		cp.add(bottomPanel);

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Exit program if close-window button clicked
		setTitle("Login Page"); // "super" JFrame sets title
		setSize(400, 150); // "super" JFrame sets initial size
		setLocationRelativeTo(null);
		setVisible(true); // "super" JFrame shows
	}

	private class BtnLoginActionListener implements ActionListener {
		// ActionEvent handler - Called back upon button-click.
		private LoginPage lp;

		public BtnLoginActionListener(LoginPage l) {
			lp = l;
		}
		
		@Override
		public void actionPerformed(ActionEvent evt) {
			FileReader fr = null;
			BufferedReader br = null;
			try {
				fr = new FileReader("users.txt");
				br = new BufferedReader(fr);
				String line;
				String[] strArray;
				boolean found = false;
				while ((line = br.readLine()) != null) {
					strArray = line.split(",");
					if ((strArray[3].equals(tfUserName.getText().trim()))
							&& (strArray[4].equals(pfPassword.getText().trim()))) {
						found = true;
						System.out.println("Login operation is successful...");
						break;
					}
				}
				if (found == false)
					System.out.println("There is not such a user...");
			} catch (IOException e) {
				// TODO Auto-generated catch block
				System.out.println("File readin error occurred...");
			} finally {
				if (fr != null) {
					try {
						fr.close();
						setVisible(false);
						ListPage mp = new ListPage(lp);
					} catch (IOException exp) {
						System.out.println("Read operattion successful however close unsuccessful...");
					}
				}
			}

		}
	}

	private class BtnRegisterListener implements ActionListener {
		// ActionEvent handler - Called back upon button-click.
		private LoginPage lp;

		public BtnRegisterListener(LoginPage l) {
			lp = l;
		}

		public void actionPerformed(ActionEvent evt) {
			setVisible(false);
			RegisterPage rp = new RegisterPage(lp);
		}
	}

	private class BtnForgotPasswordListener implements ActionListener {
		// ActionEvent handler - Called back upon button-click.
		private LoginPage lp;

		public BtnForgotPasswordListener(LoginPage l) {
			lp = l;
		}

		public void actionPerformed(ActionEvent evt) {
			setVisible(false);
			ForgotPasswordPage fp = new ForgotPasswordPage(lp);
		}
	}
}
