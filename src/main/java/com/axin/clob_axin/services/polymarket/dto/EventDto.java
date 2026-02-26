package com.axin.clob_axin.services.polymarket.dto;

import java.time.Instant;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class EventDto {

    private String id;
    private String ticker;
    private String slug;
    private String title;
    private String subtitle;
    private String description;
    private String resolutionSource;

    private Instant startDate;
    private Instant creationDate;
    private Instant endDate;

    private String image;
    private String icon;

    private Boolean active;
    private Boolean closed;
    private Boolean archived;
    @JsonProperty("new")
    private Boolean isNew;
    private Boolean featured;
    private Boolean restricted;

    private Long liquidity;
    private Long volume;
    private Long openInterest;

    private String sortBy;
    private String category;
    private String subcategory;

    private Boolean isTemplate;
    private String templateVariables;

    @JsonProperty("published_at")
    private String publishedAt;

    private String createdBy;
    private String updatedBy;

    private Instant createdAt;
    private Instant updatedAt;

    private Boolean commentsEnabled;

    private Long competitive;
    private Long volume24hr;
    private Long volume1wk;
    private Long volume1mo;
    private Long volume1yr;

    private String featuredImage;
    private String disqusThread;
    private String parentEvent;

    private Boolean enableOrderBook;

    private Long liquidityAmm;
    private Long liquidityClob;

    private Boolean negRisk;
    private String negRiskMarketID;
    private Long negRiskFeeBips;

    private Long commentCount;

    private List<String> subEvents;

    private List<MarketDto> markets;
}
