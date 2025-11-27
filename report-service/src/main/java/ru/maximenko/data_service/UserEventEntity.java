package ru.maximenko.data_service;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class UserEventEntity {

    // id не автогенерим, он будет приходить готовым с событиями
    private Long id;
    // дата события (для partition в clickhouse)
    private LocalDate eventDate;
    // время события
    private LocalDateTime eventTime;
    // тип события
    private String eventType;
}
