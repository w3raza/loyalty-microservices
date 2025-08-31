package com.loyalty.service;

import com.loyalty.dto.CardDto;
import com.loyalty.dto.GetCardsResponseDto;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CardService {

    private List<CardDto> cards = List.of(
            new CardDto(1, "1234567890", 1000),
            new CardDto(1, "1234567891", 100),
            new CardDto(2, "1234567892", 0)
    );

    public GetCardsResponseDto getCards(int customerId) {
        return new GetCardsResponseDto(cards.stream()
                .filter(c -> c.getCustomerId() == customerId)
                .collect(Collectors.toList()));
    }
}
