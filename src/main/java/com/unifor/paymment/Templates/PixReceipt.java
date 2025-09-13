package com.unifor.paymment.Templates;

public class PixReceipt extends PaymentReceiptTemplate {
    private String pixKey;

    public PixReceipt(String pixKey) {
        this.pixKey = pixKey;
    }

    @Override
    protected void printReceipt(double amount) {
        System.out.println("Pagamento via PIX");
        System.out.println("Valor: " + amount + " R$");
        System.out.println("Chave PIX: " + pixKey);
    }
}
