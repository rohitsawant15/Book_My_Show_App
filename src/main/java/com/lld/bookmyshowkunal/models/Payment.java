package com.lld.bookmyshowkunal.models;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumeratedValue;
import lombok.Data;

import java.util.Date;

@Entity
@Data
public class Payment extends BaseModel{

    private double amount;
    private Date paymentDate;

    @Enumerated(EnumType.STRING)
    private PaymentGateway paymentGateway;

    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;

    @Enumerated(value = EnumType.STRING)
    private PaymentMode paymentMode;

    private String refNumber;
}
