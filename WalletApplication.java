package telegram_wallet;

import java.math.BigDecimal;
import javax.swing.SwingUtilities;

public class WalletApplication {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            WalletModel m = new WalletModel();
            WalletView v = new WalletView();
            new WalletController(m, v);
        });
    }
}