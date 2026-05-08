package com.ra.base_spring_boot.dto.statistic.req;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RevenueStatisticRequest {

    private LocalDate fromDate; // 2026-03-02
    private LocalDate toDate;
}
