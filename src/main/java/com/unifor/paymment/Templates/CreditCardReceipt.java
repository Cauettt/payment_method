package com.unifor.paymment.Templates;

public class CreditCardReceipt extends PaymentReceiptTemplate {
    private String cardNumber;

    public CreditCardReceipt(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    protected void printReceipt(double amount) {
        System.out.println("Pagamento via CARTÃO DE CRÉDITO");
        System.out.println("Valor: " + amount + " R$");
        System.out.println("Cartão final: **** " + cardNumber.substring(cardNumber.length() - 4));
    }
}