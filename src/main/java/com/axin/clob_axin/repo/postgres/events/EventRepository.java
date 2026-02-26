package com.axin.clob_axin.repo.postgres.events;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<EventsEntity, Long> {

    Optional<EventsEntity> findByEventId(String eventId);
}