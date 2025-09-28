package effective.mobile.bank.controller;

import effective.mobile.bank.dto.CardDto;
import effective.mobile.bank.dto.CreatCardDto;
import effective.mobile.bank.dto.TransferRequest;
import effective.mobile.bank.entitiy.Card;
import effective.mobile.bank.repositories.CardReposiroty;
import effective.mobile.bank.repositories.UserRepository;

import effective.mobile.bank.service.CardService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;
import java.util.List;

@RestController
@RequiredArgsConstructor

public class CardController {
    private final CardService cardService;
    private final CardReposiroty cardReposiroty;
    private  final UserRepository userRepository;

    @GetMapping("/user/card")
    public List<CardDto> findCard(Principal principal) {
        return cardService.findAll(principal.getName());
    }
    @GetMapping("/user/card/search")
    public Page<CardDto> cardSearch(
            @RequestParam String last4,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {

        if (last4 == null || !last4.matches("\\d{4}")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "last4 must be exactly 4 digits");
        }

        Pageable pageable = PageRequest.of(page, size);
        return cardService.searchByLast4(last4, pageable);
    }

    @PostMapping("/admin/card")
    public Card createCard(@RequestBody CreatCardDto creatCardDto) {
        return cardService.create(creatCardDto);
    }
    @DeleteMapping(value = "/admin/card/{id}")
    public String delete(@PathVariable Long id) {
        cardService.delete(id);
        return "Карта успешно удаленна";
    }
    @PostMapping("user/card/transfer")
    public ResponseEntity<String> transferMoney(@RequestBody TransferRequest request) {
        try {
            cardService.transfer(request);
            return ResponseEntity.ok("Перевод выполнен успешно");
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body("Ошибка: " + ex.getMessage());
        }
    }

/*    @PutMapping(path ="/admin/card/{id}")
    public void update(@PathVariable Long id, @RequestParam(required = false)String cardState)
    {cardService.update(id,cardState);}*/




}



    /*@GetMapping("/admin/card")
    public String updateCard( Principal principal) {return principal.getName();
    }


}*/

