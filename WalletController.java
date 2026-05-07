package telegram_wallet;

import java.math.BigDecimal;

public class WalletController {
    private WalletModel model;
    private WalletView view;
    private final Long userId = 98765L;

    public WalletController(WalletModel model, WalletView view) {
        this.model = model;
        this.view = view;

        refresh();

        view.getDepositBtn().addActionListener(e -> handle("DEPOSIT"));
        view.getWithdrawBtn().addActionListener(e -> handle("WITHDRAW"));
    }

    private void handle(String type) {
        try {
            BigDecimal amount = new BigDecimal(view.getAmount());
            BigDecimal currentBalance = model.getBalance(userId);

            if (type.equals("WITHDRAW")) {
                if (amount.compareTo(currentBalance) > 0) {
                    view.showMsg("Error: Insufficient Funds!");
                    return;
                }
                amount = amount.negate(); // Subtract for withdraw
            }

            if (model.performTransaction(userId, amount, type)) {
                view.showMsg(type + " Successful!");
                refresh();
            }
        } catch (Exception ex) {
            view.showMsg("Invalid Input.");
        }
    }

    private void refresh() {
        view.setBalance(model.getBalance(userId));
    }
}