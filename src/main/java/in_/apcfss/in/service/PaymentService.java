package in_.apcfss.in.service;

import in_.apcfss.in.requests.PaymentRequest;
import in_.apcfss.in.requests.PaymentType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentService {

    private final Map<String, PaymentStrategies> paymentStrategiesMap;

    public String processPayment(PaymentRequest paymentRequest) {
        log.info("Payment Request >>> {}", paymentRequest);
        PaymentStrategies paymentStrategies = paymentStrategiesMap.get(paymentRequest.getPaymentType().getValue());
        if (paymentStrategies == null) {
            throw new IllegalArgumentException("Invalid Payment Type");
        }
        return paymentStrategies.processPayment(paymentRequest.getAmount());
    }
}
