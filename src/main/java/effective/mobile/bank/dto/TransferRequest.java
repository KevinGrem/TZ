package effective.mobile.bank.dto;

import lombok.Data;

@Data
public class TransferRequest {
    private String fromCardNumber;
    private String toCardNumber;
    private Integer amount;
}
