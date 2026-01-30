package com.coding.dto;

import lombok.Data;

@Data
public class QuoteApiResponseDto {

    private Long id;

    private String quote;

    private String author;
}
