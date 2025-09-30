import java.util.HashMap;
import java.util.Map;

public class Bank {
    private Map<String, AccountHolder> accountHolders;

    public Bank() {
        this.accountHolders = new HashMap<>();
    }

    public void addAccountHolder(AccountHolder accountHolder) {
        accountHolders.put(accountHolder.getUserId(), accountHolder);
    }

    public AccountHolder getAccountHolder(String userId) {
        return accountHolders.get(userId);
    }

    public Map<String, AccountHolder> getAccountHolders() {
        return accountHolders;
    }
}
