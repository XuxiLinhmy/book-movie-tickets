package com.ra.base_spring_boot.controller.statistic;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.dto.statistic.req.RevenueStatisticRequest;
import com.ra.base_spring_boot.dto.statistic.resp.RevenueStatisticResponse;
import com.ra.base_spring_boot.services.statistic.IRevenueStatisticService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin/statistic/revenues")
@RequiredArgsConstructor

public class RevenueStatisticController {

    private final IRevenueStatisticService service;


    // ================== NHÓM 1: THEO PHIM ==================
    @GetMapping("/movie")
    public ResponseEntity<?> getRevenueByMovie() {

        List<RevenueStatisticResponse> response = service.getRevenueByMovie();

        return ResponseEntity.ok(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(response)
                        .build()
        );
    }

    // ================== NHÓM 2: SYSTEM (DAY + WEEK) ==================
    @GetMapping("/system")
    public ResponseEntity<?> getSystemRevenue(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) LocalDate fromDate,
            @RequestParam(required = false) LocalDate toDate) {

        Map<String, Object> result = new HashMap<>();

        if (type == null) {
            // Mặc định trả cả ngày và tuần hiện tại
            Double dayRevenue = service.getRevenueByDay(null, null);
            Double weekRevenue = service.getRevenueByWeek(null, null);

            result.put("todayRevenue", dayRevenue);
            result.put("thisWeekRevenue", weekRevenue);
        } else if ("DAY".equalsIgnoreCase(type)) {

            Double dayRevenue = service.getRevenueByDay(fromDate, toDate);
            result.put("dayRevenue", dayRevenue);

        } else if ("WEEK".equalsIgnoreCase(type)) {

            Double weekRevenue = service.getRevenueByWeek(fromDate, toDate);
            result.put("weekRevenue", weekRevenue);

        } else {
            return ResponseEntity.badRequest().body(
                    ResponseWrapper.builder()
                            .status(HttpStatus.BAD_REQUEST)
                            .code(400)
                            .build()
            );
        }

        return ResponseEntity.ok(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(result)
                        .build()
        );
    }
}
