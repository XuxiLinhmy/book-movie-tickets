package com.ra.base_spring_boot.services.statistic;

import com.ra.base_spring_boot.dto.statistic.req.RevenueStatisticRequest;
import com.ra.base_spring_boot.dto.statistic.resp.RevenueStatisticResponse;

import java.time.LocalDate;
import java.util.List;

public interface IRevenueStatisticService {

    // Nhóm 1
    List<RevenueStatisticResponse> getRevenueByMovie();

    // Nhóm 2
    Double getRevenueByDay(LocalDate fromDate, LocalDate toDate);

    Double getRevenueByWeek(LocalDate fromDate, LocalDate toDate);
}
