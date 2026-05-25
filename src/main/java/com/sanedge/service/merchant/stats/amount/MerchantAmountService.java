package com.sanedge.service.merchant.stats.amount;

import java.util.List;

import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.merchant.stats.amount.MerchantResponseMonthlyAmount;
import com.sanedge.domain.response.merchant.stats.amount.MerchantResponseYearlyAmount;

import io.smallrye.mutiny.Uni;

public interface MerchantAmountService {
    Uni<ApiResponse<List<MerchantResponseMonthlyAmount>>> findMonthAmount(Long year);

    Uni<ApiResponse<List<MerchantResponseYearlyAmount>>> findYearAmount(Long year);
}
