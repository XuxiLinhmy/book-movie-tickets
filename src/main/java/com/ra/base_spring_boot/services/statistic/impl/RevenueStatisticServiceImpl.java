package com.ra.base_spring_boot.services.statistic.impl;

import com.ra.base_spring_boot.dto.statistic.req.RevenueStatisticRequest;
import com.ra.base_spring_boot.dto.statistic.resp.RevenueStatisticResponse;
import com.ra.base_spring_boot.model.constants.BookingStatus;
import com.ra.base_spring_boot.repository.statistic.IRevenueStatisticRepository;
import com.ra.base_spring_boot.services.statistic.IRevenueStatisticService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RevenueStatisticServiceImpl implements IRevenueStatisticService {

    private final IRevenueStatisticRepository repository;

    // ================== NHÓM 1 ==================
    @Override
    public List<RevenueStatisticResponse> getRevenueByMovie() {
        return repository.getRevenueByMovie();
    }

    // ================== NHÓM 2 - DAY ==================
    @Override
    public Double getRevenueByDay(LocalDate fromDate, LocalDate toDate) {
        LocalDate start = (fromDate != null) ? fromDate : LocalDate.now();
        LocalDate end = (toDate != null) ? toDate : start;

        return repository.getSystemRevenue(
                start.atStartOfDay(),
                end.atTime(23,59,59)
        );
    }

    // ================== NHÓM 2 - WEEK ==================
    @Override
    public Double getRevenueByWeek(LocalDate fromDate, LocalDate toDate) {
        LocalDate today = LocalDate.now();

        LocalDate start;
        LocalDate end;

        if (fromDate == null && toDate == null) {
            start = today.with(DayOfWeek.MONDAY);
            end = today.with(DayOfWeek.SUNDAY);
        } else {
            start = fromDate;
            end = toDate;
        }

        return repository.getSystemRevenue(
                start.atStartOfDay(),
                end.atTime(23,59,59)
        );
    }
}
