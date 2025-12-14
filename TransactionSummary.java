import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Transaction {
    String type;
    double amount;

    Transaction(String type, double amount) {
        this.type = type;
        this.amount = amount;
    }
}

public class TransactionSummary {

    public static void main(String[] args) {
        List<Transaction> transactions = List.of(
                new Transaction("CREDIT", 1000),
                new Transaction("DEBIT", 300),
                new Transaction("CREDIT", 500),
                new Transaction("DEBIT", 200)
        );

        Map<String, Double> summary =
                transactions.stream()
                            .collect(Collectors.groupingBy(
                                    t -> t.type,
                                    Collectors.summingDouble(t -> t.amount)
                            ));

        double credit = summary.getOrDefault("CREDIT", 0.0);
        double debit = summary.getOrDefault("DEBIT", 0.0);

        System.out.println("Total CREDIT: " + credit);
        System.out.println("Total DEBIT: " + debit);
        System.out.println("Net Balance: " + (credit - debit));
    }
}
