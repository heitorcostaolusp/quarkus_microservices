package com.procergs.apm.domain.evento;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EscolaSagaEvent {
    private String sagaId;
    private String eventType;
    private String entityType;
    private Long entityId;
    private Object data;
    private String status;
    private String errorMessage;
}