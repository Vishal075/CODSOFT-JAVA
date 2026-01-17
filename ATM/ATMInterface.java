import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Class to represent a bank account
class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public double getBalance() {
        return balance;
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            return true;
        }
        return false;
    }
}

// Class to represent the ATM interface
public class ATMInterface extends JFrame implements ActionListener {

    private BankAccount account;
    private JButton withdrawBtn, depositBtn, balanceBtn, exitBtn;
    private JPanel panel;
    private JLabel titleLabel;

    public ATMInterface(BankAccount account) {
        this.account = account;

        // Frame settings
        setTitle("Smart ATM Machine");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel
        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(45, 62, 80)); // Dark blue background

        // Title Label
        titleLabel = new JLabel("Welcome to Smart ATM");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBounds(80, 20, 300, 30);
        panel.add(titleLabel);

        // Withdraw Button
        withdrawBtn = new JButton("Withdraw");
        withdrawBtn.setBounds(150, 80, 150, 40);
        withdrawBtn.setBackground(new Color(26, 188, 156));
        withdrawBtn.setForeground(Color.WHITE);
        withdrawBtn.setFocusPainted(false);
        withdrawBtn.addActionListener(this);
        panel.add(withdrawBtn);

        // Deposit Button
        depositBtn = new JButton("Deposit");
        depositBtn.setBounds(150, 130, 150, 40);
        depositBtn.setBackground(new Color(52, 152, 219));
        depositBtn.setForeground(Color.WHITE);
        depositBtn.setFocusPainted(false);
        depositBtn.addActionListener(this);
        panel.add(depositBtn);

        // Check Balance Button
        balanceBtn = new JButton("Check Balance");
        balanceBtn.setBounds(150, 180, 150, 40);
        balanceBtn.setBackground(new Color(241, 196, 15));
        balanceBtn.setForeground(Color.WHITE);
        balanceBtn.setFocusPainted(false);
        balanceBtn.addActionListener(this);
        panel.add(balanceBtn);

        // Exit Button
        exitBtn = new JButton("Exit");
        exitBtn.setBounds(150, 230, 150, 40);
        exitBtn.setBackground(new Color(231, 76, 60));
        exitBtn.setForeground(Color.WHITE);
        exitBtn.setFocusPainted(false);
        exitBtn.addActionListener(this);
        panel.add(exitBtn);

        add(panel);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == withdrawBtn) {
            String amountStr = JOptionPane.showInputDialog(this, "Enter amount to withdraw:");
            try {
                double amount = Double.parseDouble(amountStr);
                if (account.withdraw(amount)) {
                    JOptionPane.showMessageDialog(this, "Withdrawal successful! Current balance: $" + account.getBalance());
                } else {
                    JOptionPane.showMessageDialog(this, "Insufficient balance or invalid amount.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        if (e.getSource() == depositBtn) {
            String amountStr = JOptionPane.showInputDialog(this, "Enter amount to deposit:");
            try {
                double amount = Double.parseDouble(amountStr);
                if (account.deposit(amount)) {
                    JOptionPane.showMessageDialog(this, "Deposit successful! Current balance: $" + account.getBalance());
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid deposit amount.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        if (e.getSource() == balanceBtn) {
            JOptionPane.showMessageDialog(this, "Your current balance is: $" + account.getBalance());
        }

        if (e.getSource() == exitBtn) {
            JOptionPane.showMessageDialog(this, "Thank you for using Smart ATM!");
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        BankAccount userAccount = new BankAccount(1000); // starting balance
        new ATMInterface(userAccount);
    }
}

