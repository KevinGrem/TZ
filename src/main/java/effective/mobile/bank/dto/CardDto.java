package effective.mobile.bank.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class CardDto {
    private String nameUser;
    private String cardNumber;
    private LocalDate date;
    private String cardState;
    private Integer balanc;
}
