package com.loyalty.dto;

import lombok.Value;

import java.util.List;

@Value
public class GetCardsResponseDto {
    List<CardDto> cards;
}
