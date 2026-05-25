package in_.apcfss.in.requests;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentRequest {

    @NotNull(message = "Amount is Mandatory Field")
    private double amount;

    @NotNull(message = "Payment Type is Mandatory Field")
    private PaymentType paymentType;
}
