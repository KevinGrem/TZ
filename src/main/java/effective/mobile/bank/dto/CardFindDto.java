package effective.mobile.bank.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.security.Principal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
public class CardFindDto {
    Principal principal;
    private String userName = principal.getName();
    private String cardNumber;
    private LocalDate date;
    private String name;
    private String cardState;
    private Integer balans;

}
