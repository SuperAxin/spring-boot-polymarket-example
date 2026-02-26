package com.axin.clob_axin.services.polymarket.dto;

import java.time.Instant;

import lombok.Data;

@Data
public class TagDto {
    private String id;
    private String label;
    private String slug;
    private Boolean forceShow;
    private String publishedAt;
    private Long createdBy;
    private Long updatedBy;
    private Instant createdAt;
    private Instant updatedAt;
    private Boolean forceHide;
    private Boolean isCarousel;
}
