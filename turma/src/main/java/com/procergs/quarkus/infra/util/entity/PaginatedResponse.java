package com.procergs.quarkus.infra.util.entity;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PaginatedResponse<E> {
    private long total;
    private int page;
    private int pageSize;
    private int pageCount;
    private boolean ascending = true;
    private List<E> data;
}
