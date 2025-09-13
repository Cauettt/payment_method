package com.unifor.paymment.strategies;

import com.unifor.paymment.Templates.PaymentReceiptTemplate;
import com.unifor.paymment.exceptions.PaymentException;
import com.unifor.paymment.interfaces.PaymentStrategy;

public class BankSlipPayment implements PaymentStrategy {
    private String barCode;
    private String assignator;
    private String typeableLine;

    public BankSlipPayment(String barCode, String assignator, String typeableLine) {
        this.barCode = barCode;
        this.assignator = assignator;
        this.typeableLine = typeableLine;
    }

    public void pay(double amount)throws PaymentException{
        if(barCode == null || barCode.length() != 44){
            throw new PaymentException("Código de barras invalido");
        }
        if(typeableLine == null){
            throw new PaymentException("Linha digitável inválida");
        }
        System.out.println("Pagamento no valor de: " + amount +"R$" + " de código de barras: " + barCode + " linha digitável: " + typeableLine + " e assinante: " + assignator);
    }

    @Override
    public String getPaymentDetails(){
        return("Código de barras: " + barCode + "Assinante" + assignator);
    }

}



