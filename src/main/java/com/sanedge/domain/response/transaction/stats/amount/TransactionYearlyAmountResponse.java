package com.sanedge.domain.response.transaction.stats.amount;

import com.sanedge.entity.transaction.TransactionYearAmount;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionYearlyAmountResponse {
    private String year;
    private Long totalAmount;

    public static TransactionYearlyAmountResponse from(TransactionYearAmount dto) {
        return TransactionYearlyAmountResponse.builder()
                .year(dto.getYear())
                .totalAmount(dto.getTotalAmount())
                .build();
    }
}