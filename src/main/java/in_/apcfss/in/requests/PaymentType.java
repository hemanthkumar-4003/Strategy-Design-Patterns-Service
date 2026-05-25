package in_.apcfss.in.requests;

import lombok.Getter;

@Getter
public enum PaymentType {
    UPI("UPI"),
    CREDIT_CARD("Card"),
    INTERNET("Internet");

    private final String value;

    PaymentType(String value) {
        this.value = value;
    }

}