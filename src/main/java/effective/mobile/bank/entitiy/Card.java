package effective.mobile.bank.entitiy;

import lombok.Data;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Data
@Table(name = "card")
public class Card {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "nameuser")
    private String nameUser;
    @Column(name = "cardnumber")
    private String cardNumber;
    @Column(name = "date")
    private LocalDate date;
    @Column(name = "cardstate")
    private String cardState;
    @Column(name = "balanc")
    private Integer balanc;
    @Column(name = "userid")
    private Long userId;
/*@ManyToOne()
@JoinColumn(name = "userid")
private User user;
    public String getLast4Digits() {
        if (cardNumber == null || cardNumber.length() < 4) {
            return null;
        }
        String digitsOnly = cardNumber.replaceAll("\\s+", "");
        if (digitsOnly.length() < 4) {
            return null;
        }
        return digitsOnly.substring(digitsOnly.length() - 4);
    }*/
}


