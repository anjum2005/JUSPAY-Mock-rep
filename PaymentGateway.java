import java.util.*;

public class PaymentGateway {

    /**
     * Processes payment requests in a retry-safe (idempotent) manner.
     *
     * @param initialBalances   Initial wallet balances of users
     * @param paymentRequests  List of payment requests
     * @return Result object containing processing results and final balances
     */
    public static Result processPayments(
            Map<String, Integer> initialBalances,
            List<PaymentRequest> paymentRequests
    ) {

        // Copy balances to avoid mutating input
        Map<String, Integer> balances = new HashMap<>(initialBalances);

        // Stores paymentId -> status to ensure idempotency
        Map<String, String> processedPayments = new HashMap<>();

        // Stores output in order
        List<String[]> results = new ArrayList<>();

        for (PaymentRequest request : paymentRequests) {

            String paymentId = request.paymentId;
            String userId = request.userId;
            int amount = request.amount;

            // 1. Duplicate check (idempotency)
            if (processedPayments.containsKey(paymentId)) {
                results.add(new String[]{paymentId, "DUPLICATE"});
                continue;
            }

            // 2. Insufficient balance check
            int currentBalance = balances.getOrDefault(userId, 0);
            if (currentBalance < amount) {
                processedPayments.put(paymentId, "FAILED_INSUFFICIENT_FUNDS");
                results.add(new String[]{paymentId, "FAILED_INSUFFICIENT_FUNDS"});
            } else {
                // 3. Successful payment
                balances.put(userId, currentBalance - amount);
                processedPayments.put(paymentId, "SUCCESS");
                results.add(new String[]{paymentId, "SUCCESS"});
            }
        }

        return new Result(results, balances);
    }
}

/* ---------- Helper Classes ---------- */

class PaymentRequest {
    String paymentId;
    String userId;
    int amount;
    int timestamp;

    PaymentRequest(String paymentId, String userId, int amount, int timestamp) {
        this.paymentId = paymentId;
        this.userId = userId;
        this.amount = amount;
        this.timestamp = timestamp;
    }
}

class Result {
    List<String[]> results;
    Map<String, Integer> finalBalances;

    Result(List<String[]> results, Map<String, Integer> finalBalances) {
        this.results = results;
        this.finalBalances = finalBalances;
    }
}
