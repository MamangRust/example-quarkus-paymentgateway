package com.sanedge.domain.response.transfer.stats.amount;

import com.sanedge.entity.transfer.TransferMonthAmount;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransferMonthAmountResponse {
    private String monthName;
    private Long totalAmount;

    public static TransferMonthAmountResponse from(TransferMonthAmount dto) {
        return TransferMonthAmountResponse.builder()
                .monthName(dto.getMonth())
                .totalAmount(dto.getTotalAmount())
                .build();
    }
}