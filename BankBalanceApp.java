import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JOptionPane;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;


class BankAccount {
	private double balance;
	
	public BankAccount(double balance) {
		this.balance = balance;
	}
	
	public void deposit(double amount) {
		if (amount > 0) {
			balance += amount;
		}
	}

	public void withdraw(double amount) {
		if (amount > 0 && amount <= balance) {
			balance -= amount;
		}
	}
	
	public double getBalance() {
		return balance;
	}
}


@SuppressWarnings("serial")
public class BankBalanceApp extends JFrame implements ActionListener {
		private BankAccount account;
		private JTextField balanceField;
		private JTextField amountField;
		private JButton depositButton;
		private JButton withdrawButton;
		private JButton closeButton;
	
		public BankBalanceApp() {
			account = new BankAccount(0);
			
			setTitle("Bank Balance App");
			setSize(500,400);
			setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			
			JPanel panel = new JPanel();
			depositButton = new JButton("Deposit");
			withdrawButton = new JButton("Withdraw");
			closeButton = new JButton("Close");
			balanceField = new JTextField("Balance: $" + account.getBalance(), 15);
			balanceField.setEditable(true);
			amountField = new JTextField(15);
			
			depositButton.addActionListener(this);
			withdrawButton.addActionListener(this);
			closeButton.addActionListener(this);
			
			panel.add(new JLabel("Balance:"));
			panel.add(depositButton);
			panel.add(withdrawButton);
			panel.add(closeButton);
			panel.add(amountField);
			panel.add(balanceField);
			
			add(panel);
		}
		
		public void actionPerformed(ActionEvent event) {
			try {
				double amount = Double.parseDouble(amountField.getText());
				if (event.getSource() == depositButton) {
					account.deposit(amount);
				} else if (event.getSource() == withdrawButton) {
					account.withdraw(amount);
				} else if (event.getSource() == closeButton) {
					JOptionPane.showMessageDialog(this, "Total Balance: $" + account.getBalance());
					System.exit(0);
				}
				balanceField.setText("Balance; $" + account.getBalance());
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(this, "Enter Vaild Amount.");
			}
				}
	
		public static void main(String[] args) {
				BankBalanceApp app = new BankBalanceApp();
				app.setVisible(true);
			};
}
			
