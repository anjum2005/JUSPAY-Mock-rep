import java.util.*;

public class Main {

    public static void main(String[] args) {

        // Initial balances
        Map<String, Integer> initialBalances = new HashMap<>();
        initialBalances.put("U1", 1000);
        initialBalances.put("U2", 300);

        // Payment requests
        List<PaymentRequest> paymentRequests = new ArrayList<>();
        paymentRequests.add(new PaymentRequest("p1", "U1", 200, 101));
        paymentRequests.add(new PaymentRequest("p2", "U2", 400, 102));
        paymentRequests.add(new PaymentRequest("p1", "U1", 200, 103)); // duplicate
        paymentRequests.add(new PaymentRequest("p3", "U1", 500, 104));

        // Process payments
        Result result = PaymentGateway.processPayments(initialBalances, paymentRequests);

        // Print results
        System.out.println("Results:");
        for (String[] res : result.results) {
            System.out.println(res[0] + " -> " + res[1]);
        }

        // Print final balances
        System.out.println("\nFinal Balances:");
        for (Map.Entry<String, Integer> entry : result.finalBalances.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
    }
}
