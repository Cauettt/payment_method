package com.unifor.paymment.builders;

import com.unifor.paymment.strategies.PixPayment;

public class PixBuilder {
    private String pixKey;
    private String beneficiary;


    public PixBuilder pixKey(String pixKey){
        this.pixKey = pixKey;
        return this;
    }

    public PixBuilder beneficiary(String beneficiary){
        this.beneficiary = beneficiary;
        return this;
    }

    public PixPayment build(){
        return new PixPayment(pixKey, beneficiary);
    }
}
