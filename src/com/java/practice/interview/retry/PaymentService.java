package com.java.practice.interview.retry;

public class PaymentService {

    private final RetryExecutor retryExecutor;

    public PaymentService(RetryExecutor retryExecutor) {
        this.retryExecutor = retryExecutor;
    }

    static void main() {
        RetryExecutor retryExecutor = new RetryExecutor(new ExponentialBackoffStrategy(3, 1000));
        PaymentService paymentService = new PaymentService(retryExecutor);

        String result = paymentService.processPayment();
        System.out.println(result);
    }
    public String processPayment() {

        return retryExecutor.execute(() -> {
            System.out.println("Calling Payment API");

            // External API call
            return "Payment Success";
        });
    }
}

