public class Main {
    public static void main(String[] args) {

        // 1. יצירת מערכת הבנק
        BankingSystem bank = new BankingSystem();

        // 2. יצירת חשבונות לפי הטבלה:
        // CheckingAccount: #1 balance=1000, overdraftLimit= -500, loanLimit=10000
        CheckingAccount c1 = new CheckingAccount(1, 1000, -500, 10000);

        // CheckingAccount: #2 balance=2000, overdraftLimit= -700, loanLimit=20000
        CheckingAccount c2 = new CheckingAccount(2, 2000, -700, 20000);

        // SavingAccount: #3 balance=3000
        SavingAccount s1 = new SavingAccount(3, 3000);

        // StudentSavingAccount: #4 balance=4000, encourageRate=0.01
        StudentSavingAccount ss1 = new StudentSavingAccount(4, 4000, 0.01);

        // 3. הוספה למערכת
        bank.addAccount(c1);
        bank.addAccount(c2);
        bank.addAccount(s1);
        bank.addAccount(ss1);

        // 4. הדפסת פרטי כל החשבונות
        System.out.println("=== כל החשבונות במערכת ===");
        bank.printAccounts();

        // 5. בדיקה עבור חשבון #1: אם הוא עו\"ש — הדפס מקסימום שניתן למשוך (מינוס+הלוואה)
        System.out.println("\n=== בדיקה לחשבון #1 ===");
        Account a1 = bank.search(1);
        if (a1 instanceof CheckingAccount) {
            CheckingAccount ca = (CheckingAccount) a1;
            double maxW = ca.getMaxWithdraw();
            System.out.println("מקסימום שניתן למשוך עם מינוס+הלוואה: " + maxW);
        } else if (a1 instanceof InterestBearing) {
            System.out.println("ריבית לשנה אחת: " + ((InterestBearing) a1).computeInterest(1));
        }

        // 6. סכום הריבית שייחשב במשך שנתיים לכל החשבונות נושאי הריבית
        double interest2y = bank.computeInterestForAllAccounts(2);
        System.out.println("\nסך הריבית לשנתיים לכל חשבונות החיסכון: " + interest2y);

        // 7. סכום כל היתרות במערכת
        double totalBalances = bank.computeTotalBalanceForAllAccounts();
        System.out.println("סך כל היתרות בבנק: " + totalBalances);
    }
}
