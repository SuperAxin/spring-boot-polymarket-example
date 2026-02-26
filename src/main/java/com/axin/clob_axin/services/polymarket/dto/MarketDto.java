package com.axin.clob_axin.services.polymarket.dto;

import java.time.Instant;
import java.util.List;

import lombok.Data;

@Data
public class MarketDto {
    private String id;
    private String question;
    private String conditionId;
    private String slug;

    private Instant startDate;
    private Instant endDate;

    private Boolean active;
    private Boolean closed;
    private Boolean archived;
    private Boolean featured;
    private Boolean restricted;

    private String category;
    private String ammType;

    private Long volumeNum;
    private Long liquidityNum;

    private Boolean enableOrderBook;

    private Long bestBid;
    private Long bestAsk;
    private Long lastTradePrice;

    private List<CategoryDto> categories;
    private List<TagDto> tags;
}
