package com.axin.clob_axin.repo.postgres.events;

import java.time.Instant;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

/*
properties 有設定 ddl-auto true
啟動 spring 時就會自動建表
*/
@Entity
@Table(name = "events")
@Data
public class EventsEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String eventId;
    private String title;

    private Instant startDate;

    private Boolean active;
}
