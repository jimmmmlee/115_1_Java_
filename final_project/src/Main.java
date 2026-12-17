import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AccountingSystem accountingSystem = new AccountingSystem();
        boolean running = true;

        while (running) {
            System.out.println("========== 個人記帳管理系統 ==========");
            System.out.println("1. 新增收入");
            System.out.println("2. 新增支出");
            System.out.println("3. 查詢全部紀錄");
            System.out.println("4. 依類別查詢紀錄");
            System.out.println("5. 查看收支統計");
            System.out.println("0. 離開系統");
            System.out.print("請選擇：");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 0) {
                System.out.println("已離開系統");
                running = false;
            } else if (choice == 1 || choice == 2) {
                if (choice == 1) {
                    System.out.println("收入類別：薪資、獎金、其他收入");
                } else {
                    System.out.println("支出類別：餐飲、交通、娛樂、購物、生活、其他支出");
                }

                System.out.print("金額：");
                int amount = scanner.nextInt();
                scanner.nextLine();
                System.out.print("類別：");
                String category = scanner.nextLine();
                System.out.print("日期（YYYY-MM-DD）：");
                String date = scanner.nextLine();
                System.out.print("備註：");
                String note = scanner.nextLine();

                String result;
                if (choice == 1) {
                    result = accountingSystem.addIncome(amount, category, date, note);
                } else {
                    result = accountingSystem.addExpense(amount, category, date, note);
                }
                System.out.println(result);
            } else if (choice == 3) {
                System.out.println(getAllRecordsResponse(accountingSystem));
            } else if (choice == 4) {
                System.out.println("所有類別：薪資、獎金、其他收入、餐飲、交通、娛樂、購物、生活、其他支出");
                System.out.print("請輸入完整類別名稱：");
                String category = scanner.nextLine();
                System.out.println(getCategoryRecordsResponse(accountingSystem, category));
            } else if (choice == 5) {
                System.out.println(getStatisticsResponse(accountingSystem));
            }
        }

        scanner.close();
    }

    static String getAllRecordsResponse(AccountingSystem accountingSystem) {
        if (accountingSystem.getRecords().isEmpty()) {
            return "目前沒有記帳紀錄";
        }

        String result = "";
        for (Transaction record : accountingSystem.getRecords()) {
            if (!result.isEmpty()) {
                result += System.lineSeparator();
            }
            result += record.toDisplayString();
        }
        return result;
    }

    static String getCategoryRecordsResponse(AccountingSystem accountingSystem, String category) {
        if (!accountingSystem.isValidCategory(category)) {
            return "拒絕：無效的類別";
        }

        ArrayList<Transaction> records = accountingSystem.getRecords(category);
        if (records.isEmpty()) {
            return "查無該類別紀錄";
        }

        String result = "";
        for (Transaction record : records) {
            if (!result.isEmpty()) {
                result += System.lineSeparator();
            }
            result += record.toDisplayString();
        }
        return result;
    }

    static String getStatisticsResponse(AccountingSystem accountingSystem) {
        if (accountingSystem.getRecords().isEmpty()) {
            return "目前沒有記帳紀錄";
        }

        return "總收入：" + accountingSystem.getTotalIncome() + " 元" + System.lineSeparator()
                + "總支出：" + accountingSystem.getTotalExpense() + " 元" + System.lineSeparator()
                + "目前餘額：" + accountingSystem.getBalance() + " 元";
    }
}
