package effective.mobile.bank.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreatCardDto {
    private String userName;
    private Integer balanc ;
}
