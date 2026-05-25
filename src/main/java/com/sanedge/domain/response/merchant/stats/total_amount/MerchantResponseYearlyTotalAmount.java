package com.sanedge.domain.response.merchant.stats.total_amount;

import com.sanedge.entity.merchant.MerchantYearlyTotalAmount;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MerchantResponseYearlyTotalAmount {
    private String reportYear;
    private Long totalAmount;

    public static MerchantResponseYearlyTotalAmount from(MerchantYearlyTotalAmount dto) {
        return MerchantResponseYearlyTotalAmount.builder()
                .reportYear(dto.getYear())
                .totalAmount(dto.getTotalAmount().longValue())
                .build();
    }
}