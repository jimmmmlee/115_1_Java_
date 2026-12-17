public class Income extends Transaction {
    public Income(int amount, String category, String date, String note) {
        super(amount, category, date, note);
    }

    @Override
    public String getType() {
        return "收入";
    }

    @Override
    public int getNetAmount() {
        return getAmount();
    }
}
