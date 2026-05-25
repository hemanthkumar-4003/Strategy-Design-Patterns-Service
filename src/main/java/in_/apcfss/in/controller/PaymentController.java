package in_.apcfss.in.controller;

import in_.apcfss.in.requests.PaymentRequest;
import in_.apcfss.in.service.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/payment")
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping(value = "/processPayment/{type}/{amount}")
    public String processPayment(@RequestBody PaymentRequest paymentRequest) {
        log.info("Initiating Payment Process..................");
        String response = paymentService.processPayment(paymentRequest);
        log.info("Payment processed Successfully..................");
        return response;
    }


}
