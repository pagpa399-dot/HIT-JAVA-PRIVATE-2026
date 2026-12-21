package controller;

import service.PaymentService;
import service.impl.MoMoPaymentService;
import service.impl.BankPaymentService;
public class PaymentController {
    private PaymentService momoService;
    private PaymentService bankService;

    public PaymentController() {
        momoService = new MoMoPaymentService();
        bankService = new BankPaymentService();
    }

    public String pay(String orderId, int method){
        try{
            if(method == 1){
                return momoService.pay(orderId);
            } else if(method == 2){
                return bankService.pay(orderId);
            } else{
                return "lua chon khong hop le";
            }
        } catch(IllegalArgumentException e){
            return e.getMessage();
        }
    }
}
