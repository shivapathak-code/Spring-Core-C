package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.sql.SQLOutput;
@Component
public class PaymentServise {
    @Autowired
    OrderServise orderServise;

//    public PaymentServise(OrderServise orderServise) {
//        this.orderServise = orderServise;
//    }

    public void Pay()
    {
        System.out.println("Payment Done");
        //orderServise.getOrderDetails();
    }
}
