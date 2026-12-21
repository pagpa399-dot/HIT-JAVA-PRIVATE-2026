package service.impl;

import service.PaymentService;

public class BankPaymentService implements PaymentService {
    @Override
    public String pay(String orderId){
        return "Đơn hàng " + orderId + " đã được thanh toán qua HITBank";
    }
}
