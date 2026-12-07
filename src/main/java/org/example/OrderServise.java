package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderServise {
    @Autowired
    private PaymentServise paymentServise;

//    public OrderServise(PaymentServise paymentServise) {
//        this.paymentServise = paymentServise;
//    }
    public void PlaceOrder()
    {
        paymentServise.Pay();
        getOrderDetails();
        System.out.println("Order Placed");
    }
    public void getOrderDetails()
    {
        System.out.println("Order Details");
    }
}
