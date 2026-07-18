
package com.example.demo.Service;

import com.example.demo.Entity.Payment;
import com.example.demo.Entity.User;

public interface PaymentService {

    Payment makePayment(Long courseId,
                        User user,
                        String paymentMethod);

}