public class AccountHolder {
    private String userId;
    private String pin;
    private String name;
    private Account account;

    public AccountHolder(String userId, String pin, String name, Account account) {
        this.userId = userId;
        this.pin = pin;
        this.name = name;
        this.account = account;
    }

    public String getUserId() {
        return userId;
    }

    public boolean validatePin(String pin) {
        return this.pin.equals(pin);
    }

    public Account getAccount() {
        return account;
    }
}
