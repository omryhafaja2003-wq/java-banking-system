import java.util.ArrayList;
import java.util.List;

public class BankingSystem {
    private final List<Account> accounts = new ArrayList<>();

    // הוספת חשבון חדש למערכת
    public void addAccount(Account account) {
        if (account == null) return;
        accounts.add(account);
    }

    // חישוב והחזרה של סך הריביות לכל החשבונות נושאי הריבית לאורך שנים
    public double computeInterestForAllAccounts(int years) {
        double sum = 0;
        for (Account a : accounts) {
            if (a instanceof InterestBearing) {
                sum += ((InterestBearing) a).computeInterest(years);
            }
        }
        return sum;
    }

    // הדפסת פרטי כל החשבונות
    public void printAccounts() {
        for (Account a : accounts) {
            System.out.println(a);
        }
    }

    // חיפוש לפי מספר חשבון: מחזיר את הראשון שנמצא (או null) ומדפיס
    public Account search(int accountNumber) {
        for (Account a : accounts) {
            if (a.getAccountNumber() == accountNumber) {
                System.out.println("נמצא חשבון: " + a);
                return a;
            }
        }
        System.out.println("לא נמצא חשבון עם מספר " + accountNumber);
        return null;
    }

    // סכום היתרות של כל החשבונות
    public double computeTotalBalanceForAllAccounts() {
        double sum = 0;
        for (Account a : accounts) sum += a.getBalance();
        return sum;
    }
}
