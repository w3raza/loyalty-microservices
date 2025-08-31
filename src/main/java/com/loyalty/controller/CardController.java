package com.loyalty.controller;

import com.loyalty.dto.GetCardsResponseDto;
import com.loyalty.service.CardService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@Slf4j
@RestController
@RequestMapping("v1/cards")
@RefreshScope
public class CardController {

    private final CardService cardService;

    private final boolean isGetCardsAllowed;

    public CardController(CardService cardService, @Value("${application.allow-get-cards:false}") boolean isGetCardsAllowed) {
        this.cardService = cardService;
        this.isGetCardsAllowed = isGetCardsAllowed;
    }

    @GetMapping
    public GetCardsResponseDto getCards(@RequestParam int customerId) {
        if (!isGetCardsAllowed) {
            log.info("Get card called, but service window is active.");
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Service window");
        }
        return cardService.getCards(customerId);
    }
}
