public class BankPaymentService implements PaymentService{
    @Override
    public void pay(String orderId){
        System.out.println("Đơn hàng " + orderId + " đã được thanh toán qua HITBank");
    }
}

