public class CheckingAccount extends Account implements Loanable {
    // הסכום המקסימלי שניתן להיות במינוס (שלילי), למשל -500
    private double overdraftLimit;   
    // תקרת הלוואה לחשבון
    private double loanLimit;

    // בנאי מלא
    public CheckingAccount(int accountNumber, double balance, double overdraftLimit, double loanLimit) {
        super(accountNumber, balance);
        setOverdraftLimit(overdraftLimit);
        setLoanLimit(loanLimit);
    }

    // setters/getters
    public void setOverdraftLimit(double overdraftLimit) {
        if (overdraftLimit > 0) overdraftLimit = -overdraftLimit; // מבטיח שלילי
        this.overdraftLimit = overdraftLimit;
    }
    public void setLoanLimit(double loanLimit) { this.loanLimit = Math.max(0, loanLimit); }

    public double getOverdraftLimit() { return overdraftLimit; }
    public double getLoanLimit() { return loanLimit; }

    // משיכה: מותר לרדת עד למסגרת המינוס (overdraftLimit)
    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("סכום משיכה חייב להיות חיובי.");
            return;
        }
        double after = balance - amount;
        if (after < overdraftLimit) {
            System.out.println("שגיאה: המשיכה חורגת ממסגרת המינוס. יתרה תישאר ללא שינוי.");
        } else {
            balance = after;
        }
    }

    // בקשת הלוואה: מאשרת אם הסכום המבוקש <= loanLimit
    @Override
    public void applyLoan(double loanAmount) {
        if (loanAmount <= 0) {
            System.out.println("סכום הלוואה חייב להיות חיובי.");
            return;
        }
        if (loanAmount <= loanLimit) {
            balance += loanAmount;
            System.out.println("הלוואה אושרה: " + loanAmount + ". יתרה חדשה: " + balance);
        } else {
            System.out.println("הלוואה נדחתה: הסכום המבוקש גבוה ממסגרת ההלוואה (" + loanLimit + ").");
        }
    }

    // כמה ניתן למשוך לכל היותר אם מנצלים גם מינוס וגם הלוואה
    public double getMaxWithdraw() {
        // ניתן להוריד את היתרה עד overdraftLimit (שלילי), וגם לקבל הלוואה עד loanLimit
        return (balance - overdraftLimit) + loanLimit;
    }

    @Override
    public String toString() {
        return "CheckingAccount{" +
                "accountNumber=" + getAccountNumber() +
                ", balance=" + balance +
                ", overdraftLimit=" + overdraftLimit +
                ", loanLimit=" + loanLimit +
                '}';
    }
}
