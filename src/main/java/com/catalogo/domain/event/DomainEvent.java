package com.catalogo.domain.event;

import java.time.LocalDateTime;

public abstract class DomainEvent {
    private final String type;
    private final LocalDateTime timestamp;
    
    protected DomainEvent(String type) {
        this.type = type;
        this.timestamp = LocalDateTime.now();
    }
    
    public String getType() {
        return type;
    }
    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
