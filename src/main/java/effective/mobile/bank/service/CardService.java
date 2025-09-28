package effective.mobile.bank.service;

import effective.mobile.bank.dto.CardDto;
import effective.mobile.bank.dto.CreatCardDto;
import effective.mobile.bank.dto.TransferRequest;
import effective.mobile.bank.entitiy.Card;
import effective.mobile.bank.repositories.CardReposiroty;
import effective.mobile.bank.repositories.UserRepository;
import effective.mobile.bank.util.CreateNumber;
import effective.mobile.bank.util.MaskCardNumber;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CardService {
    private final UserRepository userRepository;
    private final CardReposiroty cardReposiroty;
    private final MaskCardNumber maskCardNumber;


    public List<CardDto> findAll(String username) {
        MaskCardNumber maskCardNumber = new MaskCardNumber();
        List<Card> cards = new ArrayList<>(cardReposiroty.findByUserid(userRepository.findUserByUsername(username)));
        return cards.stream().map(card -> {
            String masked = maskCardNumber.mask(card.getCardNumber());
            return new CardDto(card.getNameUser(),
                    masked,
                    card.getDate(),
                    card.getCardState(),
                    card.getBalanc());
        }).collect(Collectors.toList());
        }

        public Page<CardDto> searchByLast4(String last4, Pageable pageable) {
            Page<Card> page = cardReposiroty.findByLast4Digits(last4, pageable);

            return page.map(card -> new CardDto(
                    card.getNameUser(),
                    maskCardNumber.mask(card.getCardNumber()),
                    card.getDate(),
                    card.getCardState(),
                    card.getBalanc()
            ));
        }


    public Card create(CreatCardDto creatCardDto) {
        Card card = new Card();
        CreateNumber createNumber = new CreateNumber();
        String a = createNumber.CreateNumber();

        card.setCardNumber("5432"+ a);
        LocalDate localDate = LocalDate.now();
        localDate = localDate.plusYears(10);
        card.setDate(localDate);
        card.setCardState("Активна");
        card.setBalanc(creatCardDto.getBalanc());
        card.setNameUser(userRepository.findUserNameById(userRepository.findUserByUsername(creatCardDto.getUserName())));
        card.setUserId(userRepository.findUserByUsername(creatCardDto.getUserName()));


        return cardReposiroty.save(card);
    }

    public void delete (Long id)
    { Optional<Card> card = cardReposiroty.findById(id);
        if(card.isEmpty()){ throw new IllegalStateException("card not found"); }
      cardReposiroty.deleteById(id);



    }
    public void update(Long id, String cardState) {
        Optional<Card> card = cardReposiroty.findById(id);
        if(card.isEmpty()){ throw new IllegalStateException("card not found"); }
        Card cardToUpdate = card.get();
        cardToUpdate.setCardState(cardState);
        cardReposiroty.save(cardToUpdate);
    }
    @Transactional
    public void transfer(TransferRequest request) {
        if (request.getAmount() <= 0) {
            throw new IllegalArgumentException("Сумма должна быть больше нуля");
        }

        Card fromCard = cardReposiroty.findByCardNumber(request.getFromCardNumber())
                .orElseThrow(() -> new IllegalArgumentException("Карта отправителя не найдена"));

        Card toCard = cardReposiroty.findByCardNumber(request.getToCardNumber())
                .orElseThrow(() -> new IllegalArgumentException("Карта получателя не найдена"));

        if (!fromCard.getUserId().equals(toCard.getUserId())) {
            throw new IllegalArgumentException("Нельзя переводить между картами разных пользователей");
        }

        if (fromCard.getBalanc() < request.getAmount()) {
            throw new IllegalArgumentException("Недостаточно средств");
        }

        // Списываем и зачисляем
        fromCard.setBalanc(fromCard.getBalanc() - request.getAmount());
        toCard.setBalanc(toCard.getBalanc() + request.getAmount());

       cardReposiroty.save(fromCard);
        cardReposiroty.save(toCard);
    }







   /* public void Remittance(Long id, Integer balanc)
    {
        Optional<Card> card = cardReposiroty.findById(id);
        if(card.isEmpty()){ throw new IllegalStateException("card not found");}
        Card cardToUpdate = card.get();
        balanc = cardToUpdate.getBalans() - balanc;
        cardToUpdate.setBalans(balanc);

    }*/

}
