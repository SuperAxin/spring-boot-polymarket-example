package com.axin.clob_axin.repo.postgres.events;

import org.springframework.stereotype.Service;

import com.axin.clob_axin.services.polymarket.dto.EventDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EventsService {
    private final EventRepository eventRepository;

    public EventsEntity createEvent(EventDto dto) {
        EventsEntity entity = new EventsEntity();
        entity.setEventId(dto.getId());
        entity.setTitle(dto.getTitle());
        entity.setStartDate(dto.getStartDate());
        entity.setActive(dto.getActive());

        return eventRepository.save(entity);
    }
}
