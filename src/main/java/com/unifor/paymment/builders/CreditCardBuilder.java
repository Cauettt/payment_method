package com.unifor.paymment.builders;

import com.unifor.paymment.strategies.CreditCardPayment;

public class CreditCardBuilder {
    private String cardNumber;
    private String cvv;
    private String name;
    private String expiryDate;

    public CreditCardBuilder cardNumber(String cardNumber){
        this.cardNumber = cardNumber;
        return this;
    }
    public CreditCardBuilder cvv(String cvv){
        this.cvv = cvv;
        return this;
    }
    public CreditCardBuilder name(String name){
        this.name = name;
        return this;
    }
    public CreditCardBuilder expiryDate(String expiryDate){
        this.expiryDate = expiryDate;
        return this;
    }
    public CreditCardPayment build(){
        return new CreditCardPayment(cardNumber, cvv, name,expiryDate);
    }
}
