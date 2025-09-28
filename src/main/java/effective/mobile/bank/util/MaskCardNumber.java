package effective.mobile.bank.util;

import org.springframework.stereotype.Component;

import javax.persistence.Column;

@Component
public class MaskCardNumber
{
    public String mask (String number)
    {
        String digits = number.replaceAll(" ", "");

        if (digits.length() < 4) {
            return "****"; // защита от ошибок
        }

        String last4 = digits.substring(digits.length() - 4);
        return "**** **** **** " + last4;
    }
}
