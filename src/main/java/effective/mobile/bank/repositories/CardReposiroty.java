package effective.mobile.bank.repositories;

import effective.mobile.bank.entitiy.Card;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CardReposiroty extends JpaRepository<Card, Long> {
   @Query(value = "select * from card where userid =:userid", nativeQuery = true)
   List<Card> findByUserid(Long userid);
    @Query(value = "SELECT * FROM card c " +
            "WHERE regexp_replace(c.cardnumber, '\\s', '', 'g') LIKE CONCAT('%', :last4)",
            countQuery = "SELECT count(*) FROM card c WHERE regexp_replace(c.cardnumber, '\\s', '', 'g') LIKE CONCAT('%', :last4)",
            nativeQuery = true)
    Page<Card> findByLast4Digits(@Param("last4") String last4, Pageable pageable);

    @Query("SELECT c FROM Card c WHERE REPLACE(c.cardNumber, ' ', '') LIKE %:last4")
    Optional<Card> findByCardNumberEndingWith(@Param("last4") String last4);


    Optional<Card> findByCardNumber(String cardNumber);

    List<Card> findAllByUserId(Long userId);





}

