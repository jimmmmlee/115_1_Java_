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

        if (ac21()) {
            System.out.println("AC-2.1 PASS");
            passed++;
        } else {
            System.out.println("AC-2.1 FAIL");
        }

        if (ac22()) {
            System.out.println("AC-2.2 PASS");
            passed++;
        } else {
            System.out.println("AC-2.2 FAIL");
        }

        if (ac23()) {
            System.out.println("AC-2.3 PASS");
            passed++;
        } else {
            System.out.println("AC-2.3 FAIL");
        }

        if (ac31()) {
            System.out.println("AC-3.1 PASS");
            passed++;
        } else {
            System.out.println("AC-3.1 FAIL");
        }

        if (ac32()) {
            System.out.println("AC-3.2 PASS");
            passed++;
        } else {
            System.out.println("AC-3.2 FAIL");
        }

        if (ac33()) {
            System.out.println("AC-3.3 PASS");
            passed++;
        } else {
            System.out.println("AC-3.3 FAIL");
        }

        System.out.println("通過 " + passed + " / 9 條");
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

    private static boolean ac21() {
        AccountingSystem system = new AccountingSystem();
        system.addExpense(150, "餐飲", "2026-12-17", "午餐");
        system.addExpense(50, "交通", "2026-12-18", "");
        system.addExpense(100, "餐飲", "2026-12-19", "晚餐");

        ArrayList<Transaction> records = system.getRecords();
        return records.size() == 3
                && records.get(0).getAmount() == 150
                && records.get(0).getCategory().equals("餐飲")
                && records.get(0).getDate().equals("2026-12-17")
                && records.get(0).getNote().equals("午餐")
                && records.get(0).getType().equals("支出")
                && records.get(0).toDisplayString().equals("2026-12-17｜支出｜餐飲｜150 元｜午餐")
                && records.get(1).getAmount() == 50
                && records.get(1).getCategory().equals("交通")
                && records.get(1).getDate().equals("2026-12-18")
                && records.get(1).getNote().equals("")
                && records.get(1).toDisplayString().equals("2026-12-18｜支出｜交通｜50 元｜無")
                && records.get(2).getAmount() == 100
                && records.get(2).getCategory().equals("餐飲")
                && records.get(2).getDate().equals("2026-12-19")
                && records.get(2).getNote().equals("晚餐")
                && records.get(2).toDisplayString().equals("2026-12-19｜支出｜餐飲｜100 元｜晚餐")
                && system.getRecords().get(1).getNote().equals("");
    }

    private static boolean ac22() {
        AccountingSystem system = new AccountingSystem();
        system.addExpense(150, "餐飲", "2026-12-17", "午餐");
        system.addExpense(50, "交通", "2026-12-18", "");
        system.addExpense(100, "餐飲", "2026-12-19", "晚餐");

        ArrayList<Transaction> records = system.getRecords("餐飲");
        return records.size() == 2
                && records.get(0).getAmount() == 150
                && records.get(0).getCategory().equals("餐飲")
                && records.get(0).getDate().equals("2026-12-17")
                && records.get(1).getAmount() == 100
                && records.get(1).getCategory().equals("餐飲")
                && records.get(1).getDate().equals("2026-12-19")
                && Main.getCategoryRecordsResponse(system, "餐飲").equals(
                        "2026-12-17｜支出｜餐飲｜150 元｜午餐" + System.lineSeparator()
                                + "2026-12-19｜支出｜餐飲｜100 元｜晚餐");
    }

    private static boolean ac23() {
        AccountingSystem system = new AccountingSystem();
        system.addExpense(50, "餐飲", "2026-12-17", "午餐");
        boolean noEntertainmentRecords = Main.getCategoryRecordsResponse(system, "娛樂")
                .equals("查無該類別紀錄");
        boolean invalidCategoryRejected = Main.getCategoryRecordsResponse(system, "不存在的類別")
                .equals("拒絕：無效的類別");

        AccountingSystem emptySystem = new AccountingSystem();
        boolean emptyAllRecords = Main.getAllRecordsResponse(emptySystem)
                .equals("目前沒有記帳紀錄");

        return noEntertainmentRecords && invalidCategoryRejected && emptyAllRecords;
    }

    private static boolean ac31() {
        AccountingSystem system = new AccountingSystem();
        system.addIncome(10000, "薪資", "2026-12-17", "");
        system.addIncome(5000, "獎金", "2026-12-17", "");

        return system.getTotalIncome() == 15000
                && system.getTotalExpense() == 0
                && system.getBalance() == 15000
                && Main.getStatisticsResponse(system).equals(
                        "總收入：15000 元" + System.lineSeparator()
                                + "總支出：0 元" + System.lineSeparator()
                                + "目前餘額：15000 元");
    }

    private static boolean ac32() {
        AccountingSystem system = new AccountingSystem();
        system.addIncome(10000, "薪資", "2026-12-17", "");
        system.addExpense(2000, "餐飲", "2026-12-17", "");
        system.addExpense(500, "交通", "2026-12-17", "");

        boolean firstStatisticsCorrect = system.getTotalIncome() == 10000
                && system.getTotalExpense() == 2500
                && system.getBalance() == 7500
                && Main.getStatisticsResponse(system).equals(
                        "總收入：10000 元" + System.lineSeparator()
                                + "總支出：2500 元" + System.lineSeparator()
                                + "目前餘額：7500 元");

        system.addExpense(8000, "購物", "2026-12-17", "");
        return firstStatisticsCorrect
                && system.getTotalIncome() == 10000
                && system.getTotalExpense() == 10500
                && system.getBalance() == -500
                && Main.getStatisticsResponse(system).equals(
                        "總收入：10000 元" + System.lineSeparator()
                                + "總支出：10500 元" + System.lineSeparator()
                                + "目前餘額：-500 元");
    }

    private static boolean ac33() {
        AccountingSystem system = new AccountingSystem();
        int originalCount = system.getRecords().size();
        int originalBalance = system.getBalance();

        return Main.getStatisticsResponse(system).equals("目前沒有記帳紀錄")
                && system.getRecords().size() == originalCount
                && system.getBalance() == originalBalance
                && system.getTotalIncome() == 0
                && system.getTotalExpense() == 0;
    }
}
