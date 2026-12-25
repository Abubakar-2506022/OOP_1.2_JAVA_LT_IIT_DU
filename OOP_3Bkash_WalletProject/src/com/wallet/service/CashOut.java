 cpackage com.wallet.service;

import com.wallet.exception.WalletException;
import com.wallet.model.*;

import java.util.concurrent.ThreadLocalRandom;

public class CashOut extends Service {
    private static final double CHARGE_PER_1000 = 18.50;

    public CashOut() { super("5", "Cash Out"); }

    @Override
    public void run(PersonalAccount user, WalletStore store, Input input) throws WalletException {
        String channel = input.choose("Cash Out from", "Agent", "ATM");
        if (channel.equals("ATM")) {
            user.verifyPin(input.text("PIN"));
            int code = ThreadLocalRandom.current().nextInt(100000, 1000000);
            System.out.println("ATM code : " + code);
            return;
        }
        AgentAccount agent = store.find(input.text("Agent number"), AgentAccount.class);
        double amount = input.amount("Amount");
        double charge = amount * CHARGE_PER_1000 / 1000;
        user.verifyPin(input.text("PIN"));
        user.debit(TxnType.CASH_OUT, amount, charge, "agent " + agent.getNumber());
        agent.credit(TxnType.RECEIVED, amount, "from " + user.getNumber());
        System.out.printf("Cash out successful. Charge: %.2f%n", charge);
    }
}
