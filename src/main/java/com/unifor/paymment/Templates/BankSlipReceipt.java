package com.unifor.paymment.Templates;

public class BankSlipReceipt extends PaymentReceiptTemplate {
    private String barCode;
    private String assignator;

    public BankSlipReceipt(String barCode, String assignator) {
        this.barCode = barCode;
        this.assignator = assignator;
    }

    @Override
    protected void printReceipt(double amount) {
        System.out.println("Pagamento via BOLETO");
        System.out.println("Valor: " + amount + " R$");
        System.out.println("Código de barras: " + barCode);
        System.out.println("Banco: " + assignator);

    }

}