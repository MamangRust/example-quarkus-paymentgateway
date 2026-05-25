package com.sanedge.service.merchant.stats.totalamount;

import java.util.List;

import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.merchant.stats.total_amount.MerchantResponseMonthlyTotalAmount;
import com.sanedge.domain.response.merchant.stats.total_amount.MerchantResponseYearlyTotalAmount;

import io.smallrye.mutiny.Uni;

public interface MerchantTotalAmountService {
    Uni<ApiResponse<List<MerchantResponseMonthlyTotalAmount>>> findMonthTotalAmount(Long year);

    Uni<ApiResponse<List<MerchantResponseYearlyTotalAmount>>> findYearTotalAmount(Long year);
}
