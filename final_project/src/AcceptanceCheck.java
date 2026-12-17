import java.util.ArrayList;

public class AcceptanceCheck {
    public static void main(String[] args) {
        int passed = 0;

        if (ac11()) {
            System.out.println("AC-1.1 PASS");
            passed++;
        } else {
            System.out.println("AC-1.1 FAIL");
        }

        if (ac12()) {
            System.out.println("AC-1.2 PASS");
            passed++;
        } else {
            System.out.println("AC-1.2 FAIL");
        }

        if (ac13()) {
            System.out.println("AC-1.3 PASS");
            passed++;
        } else {
            System.out.println("AC-1.3 FAIL");
        }

        System.out.println("通過 " + passed + " / 3 條");
    }

    private static boolean ac11() {
        AccountingSystem system = new AccountingSystem();
        String result = system.addIncome(10000, "薪資", "2026-12-17", "打工薪水");
        ArrayList<Transaction> records = system.getRecords();

        return "成功：已新增收入 10000 元".equals(result)
                && records.size() == 1
                && system.getBalance() == 10000
                && records.get(0) instanceof Income
                && records.get(0).getType().equals("收入")
                && records.get(0).getAmount() == 10000
                && records.get(0).getCategory().equals("薪資")
                && records.get(0).getDate().equals("2026-12-17")
                && records.get(0).getNote().equals("打工薪水");
    }

    private static boolean ac12() {
        AccountingSystem system = new AccountingSystem();
        String result = system.addExpense(150, "餐飲", "2026-12-17", "午餐");
        ArrayList<Transaction> records = system.getRecords();

        return "成功：已新增支出 150 元".equals(result)
                && records.size() == 1
                && system.getBalance() == -150
                && records.get(0) instanceof Expense
                && records.get(0).getType().equals("支出")
                && records.get(0).getAmount() == 150
                && records.get(0).getCategory().equals("餐飲")
                && records.get(0).getDate().equals("2026-12-17")
                && records.get(0).getNote().equals("午餐");
    }

    private static boolean ac13() {
        AccountingSystem system = new AccountingSystem();
        system.addIncome(10000, "薪資", "2026-12-17", "打工薪水");
        int originalCount = system.getRecords().size();
        int originalBalance = system.getBalance();

        boolean negativeAmountRejected = "拒絕：金額必須大於 0".equals(
                system.addExpense(-100, "餐飲", "2026-12-17", "測試"));
        boolean zeroAmountRejected = "拒絕：金額必須大於 0".equals(
                system.addExpense(0, "餐飲", "2026-12-17", "測試"));
        boolean invalidCategoryRejected = "拒絕：類別不符合收支類型".equals(
                system.addExpense(100, "薪資", "2026-12-17", "測試"));
        boolean amountErrorHasPriority = "拒絕：金額必須大於 0".equals(
                system.addExpense(-100, "薪資", "2026-12-17", "測試"));

        return negativeAmountRejected
                && zeroAmountRejected
                && invalidCategoryRejected
                && amountErrorHasPriority
                && system.getRecords().size() == originalCount
                && system.getBalance() == originalBalance;
    }
}
