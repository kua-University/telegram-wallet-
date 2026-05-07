package telegram_wallet;

import java.math.BigDecimal;
import java.sql.*;

public class WalletModel {
    // UPDATE THESE TO YOUR DATABASE SETTINGS
    private final String url = "jdbc:postgresql://localhost:5432/telegram_wallet_db"; 
    private final String user = "postgres";
    private final String password = "0274";

    public BigDecimal getBalance(Long id) {
        String sql = "SELECT balance FROM wallet WHERE telegram_id = ?";
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) return rs.getBigDecimal("balance");
        } catch (SQLException e) { e.printStackTrace(); }
        return BigDecimal.ZERO;
    }

    // This method handles both Balance Update and Transaction Logging in one go
    public boolean performTransaction(Long id, BigDecimal amount, String type) {
        String updateWallet = "UPDATE wallet SET balance = balance + ? WHERE telegram_id = ?";
        String logTrans = "INSERT INTO transactions (telegram_id, type, amount) VALUES (?, ?, ?)";
        
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            conn.setAutoCommit(false); // Start Transaction
            
            try (PreparedStatement p1 = conn.prepareStatement(updateWallet);
                 PreparedStatement p2 = conn.prepareStatement(logTrans)) {
                
                // Update Balance
                p1.setBigDecimal(1, amount);
                p1.setLong(2, id);
                p1.executeUpdate();
                
                // Log History
                p2.setLong(1, id);
                p2.setString(2, type);
                p2.setBigDecimal(3, amount.abs());
                p2.executeUpdate();
                
                conn.commit(); // Save changes
                return true;
            } catch (SQLException e) {
                conn.rollback();
                e.printStackTrace();
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }
}