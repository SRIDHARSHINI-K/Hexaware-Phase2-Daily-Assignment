
import java.time.LocalDateTime;
import java.time.Duration;

class BankTransaction {
    int transactionId;
    String account;
    double amount;
    String merchant;
    LocalDateTime time;

    BankTransaction(int id, String acc, double amt,
                    String mer, LocalDateTime t) {
        transactionId = id;
        account = acc;
        amount = amt;
        merchant = mer;
        time = t;
    }
}

public class Task3_DuplicateDetection {
    public static void main(String[] args) {

        BankTransaction[] transactions = {
            new BankTransaction(101, "A101", 500, "Amazon",
                LocalDateTime.parse("2026-12-20T10:00:00")),

            new BankTransaction(102, "A101", 500, "Amazon",
                LocalDateTime.parse("2026-12-20T10:00:30")),

            new BankTransaction(103, "A102", 500, "Amazon",
                LocalDateTime.parse("2026-12-20T10:00:40")),

            new BankTransaction(104, "A101", 700, "Amazon",
                LocalDateTime.parse("2026-12-20T10:00:45")),

            new BankTransaction(105, "A101", 500, "Amazon",
                LocalDateTime.parse("2026-12-20T10:02:00"))
        };

        System.out.println("Duplicate Transactions:");

        for (int i = 0; i < transactions.length; i++) {

            for (int j = i + 1; j < transactions.length; j++) {

                if (transactions[i].account.equals(transactions[j].account)
                    && transactions[i].amount == transactions[j].amount
                    && transactions[i].merchant.equals(transactions[j].merchant)) {

                    long seconds = Math.abs(
                        Duration.between(
                            transactions[i].time,
                            transactions[j].time
                        ).getSeconds()
                    );

                    if (seconds <= 60) {
                        System.out.println(
                            "Transaction " + transactions[j].transactionId
                            + " is duplicate of Transaction "
                            + transactions[i].transactionId
                        );
                    }
                }
            }
        }
    }
}
