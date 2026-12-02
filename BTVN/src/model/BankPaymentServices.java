package model;

public class BankPaymentServices implements PaymentService {
    @Override
        public void pay(String orderId) {
        System.out.println("Thanh toan don hang " + orderId + " qua HITBank thanh cong!");
    }
}
