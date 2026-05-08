package com.ra.base_spring_boot.dto.statistic.resp;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class RevenueStatisticResponse {

    private String groupKey;   // movie name OR date OR month
    private Double totalRevenue;

}
