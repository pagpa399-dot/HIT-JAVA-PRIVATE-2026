package service.impl;

import service.PaymentService;

public class MoMoPaymentService implements PaymentService {
    @Override
    public String pay(String orderId) {
        return "Don hang" + orderId + "da duoc thanh toan qua MoMo";
    }
}