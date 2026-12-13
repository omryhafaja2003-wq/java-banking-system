public abstract class Account {
    // תכונות
    private final int accountNumber; // מזהה ייחודי
    protected double balance;        // יתרה נוכחית

    // בנאי
    public Account(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // פעולות כלליות
    public abstract void withdraw(double amount);  // כל חשבון מיישם בדרך ייחודית
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("סכום הפקדה חייב להיות חיובי.");
            return;
        }
        balance += amount;
    }

    // getters
    public int getAccountNumber() { return accountNumber; }
    public double getBalance() { return balance; }

    // equals לפי מספר חשבון
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Account)) return false;
        return this.accountNumber == ((Account) o).accountNumber;
    }

    @Override
    public String toString() {
        return "Account #" + accountNumber + ", balance=" + balance;
    }
}
