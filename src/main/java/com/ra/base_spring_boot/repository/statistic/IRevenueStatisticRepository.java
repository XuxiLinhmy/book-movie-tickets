package com.ra.base_spring_boot.repository.statistic;

import com.ra.base_spring_boot.dto.statistic.resp.RevenueStatisticResponse;
import com.ra.base_spring_boot.model.constants.PaymentStatus;
import com.ra.base_spring_boot.model.entity.booking.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface IRevenueStatisticRepository extends JpaRepository<Payment, Long> {

    // ================== NHÓM 1: THEO PHIM ==================
    @Query("""
        SELECT new com.ra.base_spring_boot.dto.statistic.resp.RevenueStatisticResponse(
            m.title,
            SUM(p.amount)
        )
        FROM Payment p
        JOIN p.booking b
        JOIN b.showTime st
        JOIN st.movie m
        WHERE p.paymentStatus = com.ra.base_spring_boot.model.constants.PaymentStatus.COMPLETED
        GROUP BY m.title
        ORDER BY SUM(p.amount) DESC
    """)
    List<RevenueStatisticResponse> getRevenueByMovie();


    // ================== NHÓM 2: TỔNG HỆ THỐNG ==================
    @Query("""
        SELECT COALESCE(SUM(p.amount), 0)
        FROM Payment p
        WHERE p.paymentStatus = com.ra.base_spring_boot.model.constants.PaymentStatus.COMPLETED
        AND p.paymentTime BETWEEN :from AND :to
    """)
    Double getSystemRevenue(
            @Param("from") LocalDateTime from,
            @Param("to") LocalDateTime to
    );

    // ================== EXPORT EXCEL (CÁCH 1) ==================
    @Query("""
        SELECT m.title,
               COALESCE(SUM(p.amount),0)
        FROM Payment p
        JOIN p.booking b
        JOIN b.showTime st
        JOIN st.movie m
        WHERE p.paymentStatus = :status
        AND p.paymentTime BETWEEN :from AND :to
        GROUP BY m.title
        ORDER BY SUM(p.amount) DESC
    """)
    List<Object[]> revenueByMovieExportExcel(
            @Param("status") PaymentStatus status,
            @Param("from") LocalDateTime from,
            @Param("to") LocalDateTime to
    );
}
