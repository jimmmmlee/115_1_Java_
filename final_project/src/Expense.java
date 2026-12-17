public class Expense extends Transaction {
    public Expense(int amount, String category, String date, String note) {
        super(amount, category, date, note);
    }

    @Override
    public String getType() {
        return "支出";
    }

    @Override
    public int getNetAmount() {
        return -getAmount();
    }
}
