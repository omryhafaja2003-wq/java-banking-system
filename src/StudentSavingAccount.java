
public class StudentSavingAccount extends SavingAccount {
    private double encourageRate;  
    public StudentSavingAccount(int accountNumber, double balance, double encourageRate) {
        super(accountNumber, balance);
        setEncourageRate(encourageRate);
    }

    public double getEncourageRate() { return encourageRate; }
    public void setEncourageRate(double encourageRate) { this.encourageRate = Math.max(0, encourageRate); }

    public double computeInterest(int years) {
        if (years <= 0) return 0;
        return getBalance() * (INTEREST_RATE + encourageRate) * years;
    }

    @Override
    public String toString() {
        return "StudentSavingAccount{" +
                "accountNumber=" + getAccountNumber() +
                ", balance=" + getBalance() +
                ", encourageRate=" + encourageRate +
                '}';
    }
}
