package com.unifor.paymment.builders;

import com.unifor.paymment.strategies.BankSlipPayment;

public class BankSlipBuilder {
    private String barCode;
    private String assignator;
    private String typeableLine;

    public BankSlipBuilder barCode(String barCode){
        this.barCode = barCode;
        return this;
    }
    public BankSlipBuilder assignator(String assignator){
        this.assignator = assignator;
        return this;
    }
    public BankSlipBuilder typeableLine(String typeableLine){
        this.typeableLine = typeableLine;
        return this;
    }
    public BankSlipPayment build(){
        return new BankSlipPayment(barCode, assignator, typeableLine);
    }
}
