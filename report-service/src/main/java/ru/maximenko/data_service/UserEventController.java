package ru.maximenko.data_service;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class UserEventController {

    private final JdbcTemplate jdbcTemplate;

    @PostMapping("/events")
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, Object> addEvents(@RequestBody List<ru.maximenko.data.model.UserEvent> events) {

        events.forEach(dto -> {
            // случайный ID для ClickHouse
            long randomId = Math.abs(UUID.randomUUID().getLeastSignificantBits());
            // OffsetDateTime из запроса преобразуем в LocalDateTime
            LocalDateTime eventDateTime = dto.getEventTime().toLocalDateTime();
            LocalDate eventDate = eventDateTime.toLocalDate();
            jdbcTemplate.update(
                    "INSERT INTO analytics.user_events (event_date, event_time, id, event_type) VALUES (?, ?, ?, ?)",
                    eventDate,
                    eventDateTime,
                    randomId,
                    dto.getEventType()
            );
        });
        return Map.of(
                "written", events.size(),
                "table", "analytics.user_events"
        );
    }
}