package com.axin.clob_axin.services.polymarket.dto;

import java.time.Instant;

import lombok.Data;

@Data
public class CategoryDto {
    private String id;
    private String label;
    private String parentCategory;
    private String slug;
    private String publishedAt;
    private String createdBy;
    private String updatedBy;
    private Instant createdAt;
    private Instant updatedAt;
}
