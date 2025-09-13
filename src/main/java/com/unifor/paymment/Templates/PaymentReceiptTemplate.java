package com.unifor.paymment.Templates;

public abstract class PaymentReceiptTemplate {

    protected void printHeader() {
        System.out.println("===== RECIBO DE PAGAMENTO =====");
    }

    protected abstract void printReceipt(double amount);

    protected void printFooter() {
        System.out.println("===== FIM DO RECIBO =====\n");
    }

    public final void generate(double amount) {
        printHeader();
        printReceipt(amount);
        printFooter();
    }

}


