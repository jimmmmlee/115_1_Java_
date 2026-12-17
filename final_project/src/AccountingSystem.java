import java.util.ArrayList;

public class AccountingSystem {
    private ArrayList<Transaction> records;

    public AccountingSystem() {
        records = new ArrayList<Transaction>();
    }

    public String addIncome(int amount, String category, String date, String note) {
        if (amount <= 0) {
            return "拒絕：金額必須大於 0";
        }
        if (!isIncomeCategory(category)) {
            return "拒絕：類別不符合收支類型";
        }
        records.add(new Income(amount, category, date, note));
        return "成功：已新增收入 " + amount + " 元";
    }

    public String addExpense(int amount, String category, String date, String note) {
        if (amount <= 0) {
            return "拒絕：金額必須大於 0";
        }
        if (!isExpenseCategory(category)) {
            return "拒絕：類別不符合收支類型";
        }
        records.add(new Expense(amount, category, date, note));
        return "成功：已新增支出 " + amount + " 元";
    }

    public ArrayList<Transaction> getRecords() {
        return new ArrayList<Transaction>(records);
    }

    public ArrayList<Transaction> getRecords(String category) {
        ArrayList<Transaction> matchingRecords = new ArrayList<Transaction>();
        for (Transaction record : records) {
            if (record.getCategory().equals(category)) {
                matchingRecords.add(record);
            }
        }
        return matchingRecords;
    }

    public int getBalance() {
        int balance = 0;
        for (Transaction record : records) {
            balance += record.getNetAmount();
        }
        return balance;
    }

    public int getTotalIncome() {
        int totalIncome = 0;
        for (Transaction record : records) {
            if (record instanceof Income) {
                totalIncome += record.getAmount();
            }
        }
        return totalIncome;
    }

    public int getTotalExpense() {
        int totalExpense = 0;
        for (Transaction record : records) {
            if (record instanceof Expense) {
                totalExpense += record.getAmount();
            }
        }
        return totalExpense;
    }

    public boolean isValidCategory(String category) {
        return isIncomeCategory(category) || isExpenseCategory(category);
    }

    private boolean isIncomeCategory(String category) {
        return "薪資".equals(category)
                || "獎金".equals(category)
                || "其他收入".equals(category);
    }

    private boolean isExpenseCategory(String category) {
        return "餐飲".equals(category)
                || "交通".equals(category)
                || "娛樂".equals(category)
                || "購物".equals(category)
                || "生活".equals(category)
                || "其他支出".equals(category);
    }
}
