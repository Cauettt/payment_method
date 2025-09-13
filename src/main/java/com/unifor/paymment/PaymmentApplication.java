package com.unifor.paymment;

import com.unifor.paymment.Templates.BankSlipReceipt;
import com.unifor.paymment.builders.BankSlipBuilder;
import com.unifor.paymment.builders.PixBuilder;
import com.unifor.paymment.context.PaymentContext;
import com.unifor.paymment.exceptions.PaymentException;
import com.unifor.paymment.factories.PaymentFactory;
import com.unifor.paymment.interfaces.PaymentStrategy;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PaymmentApplication {

	public static void main(String[] args) {
		SpringApplication.run(PaymmentApplication.class, args);

        try {
            PaymentStrategy creditcard = PaymentFactory.createPayment(
                    "creditcard",
                    "1234567812345678",
                    "Jully Emerson",
                    "Cauet",
                    "12/26"
            );

            PaymentContext context1 = new PaymentContext(creditcard);
            context1.executePayment(55.17);

            PaymentStrategy pix = new PixBuilder()
                    .beneficiary("Cauet")
                    .pixKey("12345")
                    .build();


            PaymentContext context2 = new PaymentContext(pix);
            context2.executePayment(112);

            PaymentStrategy bankSlip = new BankSlipBuilder()
                    .barCode("12345678901234567890123456789012345678901234")
                    .typeableLine("teste")
                    .assignator("Cauet")
                    .build();

            PaymentContext context3 = new PaymentContext(bankSlip);
            context3.executePayment(333);
            BankSlipReceipt receipt = new BankSlipReceipt(
                    "12345678901234567890123456789012345678901234",
                    "Banco X"
            );
            receipt.generate(333);

g
        }catch(PaymentException e){
            System.out.println("Erro: "+ e.getMessage());
        }

	}

}
