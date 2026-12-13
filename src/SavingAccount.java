// חשבון חיסכון רגיל: נושא ריבית
public class SavingAccount extends Account implements InterestBearing {

    public SavingAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    // אסור לרדת מתחת ל-0
    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("סכום משיכה חייב להיות חיובי.");
            return;
        }
        double after = balance - amount;
        if (after < 0) {
            System.out.println("שגיאה: לא ניתן למשוך מעבר ליתרה. המשיכה בוטלה.");
        } else {
            balance = after;
        }
    }

    // ריבית: balance * INTEREST_RATE * years
    @Override
    public double computeInterest(int years) {
        if (years <= 0) return 0;
        return balance * INTEREST_RATE * years;
    }

    @Override
    public String toString() {
        return "SavingAccount{" +
                "accountNumber=" + getAccountNumber() +
                ", balance=" + balance +
                '}';
    }
}
