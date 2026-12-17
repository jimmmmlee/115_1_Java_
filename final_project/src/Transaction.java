public abstract class Transaction {
    private int amount;
    private String category;
    private String date;
    private String note;

    public Transaction(int amount, String category, String date, String note) {
        this.amount = amount;
        this.category = category;
        this.date = date;
        this.note = note;
    }

    public int getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public String getDate() {
        return date;
    }

    public String getNote() {
        return note;
    }

    public abstract String getType();

    public abstract int getNetAmount();

    public String toDisplayString() {
        String displayNote = note.isEmpty() ? "無" : note;
        return date + "｜" + getType() + "｜" + category + "｜"
                + amount + " 元｜" + displayNote;
    }
}
