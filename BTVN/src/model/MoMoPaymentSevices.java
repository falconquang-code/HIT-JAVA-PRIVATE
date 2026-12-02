package model;

public class MoMoPaymentSevices implements PaymentService{
    @Override
    public void pay(String orderId) {
        System.out.println("Thanh toan don hang " + orderId + " qua MoMo thanh cong!");
    }
}
