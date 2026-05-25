package in_.apcfss.in.service.impl;

import in_.apcfss.in.service.PaymentStrategies;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component(value = "INTERNET")
public class InternetBankingPaymentServiceImpl implements PaymentStrategies {


    @Override
    public String processPayment(double amount) {
        log.info("Processing Internet Banking Payment.....................");
        return "Your payment of " + amount + " has been successfully completed via Internet Banking.";
    }
}
