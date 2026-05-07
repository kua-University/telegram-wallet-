package telegram_wallet;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;

public class WalletView {
    private JFrame frame;
    private JLabel balanceLabel;
    private JTextField amountField;
    private JButton depositBtn, withdrawBtn;

    public WalletView() {
        frame = new JFrame("Telegram Wallet v2.0 (PostgreSQL)");
        frame.setSize(400, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(5, 1, 10, 10));

        balanceLabel = new JLabel("Balance: $0.00", SwingConstants.CENTER);
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 24));
        
        amountField = new JTextField();
        amountField.setHorizontalAlignment(JTextField.CENTER);
        amountField.setBorder(BorderFactory.createTitledBorder("Enter Amount"));

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 5, 5));
        depositBtn = new JButton("Deposit");
        withdrawBtn = new JButton("Withdraw");
        
        buttonPanel.add(depositBtn);
        buttonPanel.add(withdrawBtn);

        frame.add(balanceLabel);
        frame.add(amountField);
        frame.add(buttonPanel);
        
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public void setBalance(BigDecimal b) { balanceLabel.setText("Balance: $" + b); }
    public String getAmount() { return amountField.getText(); }
    public JButton getDepositBtn() { return depositBtn; }
    public JButton getWithdrawBtn() { return withdrawBtn; }
    public void showMsg(String m) { JOptionPane.showMessageDialog(frame, m); }
}