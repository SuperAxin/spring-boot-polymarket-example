package com.axin.clob_axin.services.polymarket;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.axin.clob_axin.repo.postgres.events.EventsService;
import com.axin.clob_axin.services.polymarket.dto.EventDto;

import lombok.Data;
import reactor.core.publisher.Mono;

@Service
public class PolyService {

    private static final String dataUrl = "https://data-api.polymarket.com";
    private static final String gammaUrl = "https://gamma-api.polymarket.com";
    private static final String clobUrl = "https://clob.polymarket.com";

    private final WebClient dataClient;
    private final WebClient clobClient;
    private final WebClient gammaClient;

    private final EventsService eventsService;

    /*
     * 建構子在 Class 被建立時就會被呼叫
     * 建構子必須符合 3 個規則
     * 1. 名字要跟 class 一樣
     * 2. 沒有回傳型別（連 void 也不能寫）
     * 3. 可以有參數
     */
    public PolyService(WebClient.Builder builder, EventsService eventsService) {

        this.dataClient = builder.baseUrl(dataUrl).build();
        this.clobClient = builder.baseUrl(clobUrl).build();
        this.gammaClient = builder.baseUrl(gammaUrl).build();

        this.eventsService = eventsService;

        this.run();
    }

    private void run() {
        System.out.println("PolyService Running!");
        this.testGetOk();
        this.testGetServerTime();
        this.testEvents("114242");
    }

    private void testGetOk() {
        System.out.println("Test getOk method");
        OkRsp okRsp = this.getOk().block();
        System.out.println(okRsp.data);
    }

    private void testGetServerTime() {
        System.out.println("Test getServerTime method");
        Long serverTimeRsp = this.getServerTime().block();
        System.out.println(serverTimeRsp);
    }

    private void testEvents(String eventId) {

        System.out.println("Test getEventById method");
        EventDto eventRsp = this.getEventById(eventId).block();
        System.out.println(eventRsp);

        this.eventsService.createEvent(eventRsp);
    }

    public Mono<OkRsp> getOk() {
        return dataClient.get()
                .uri("/")
                .retrieve()
                .bodyToMono(OkRsp.class);
    }

    // 回傳是 text/plain 做兩次轉換
    public Mono<Long> getServerTime() {
        return clobClient.get()
                .uri("/time")
                .retrieve()
                .bodyToMono(String.class)
                .map(Long::parseLong);
    }

    public Mono<EventDto> getEventById(String id) {
        return gammaClient.get()
                .uri("/events/{id}", id)
                .retrieve()
                .bodyToMono(EventDto.class);
    }

    /*
     * class 內部建立DTO要記得加static 否則會報錯
     * 不然也可以另外新增 OkRsp.java 把 DTO 獨立出來
     */
    @Data
    public static class OkRsp {
        private String data;
    }
}
