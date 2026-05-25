package com.sanedge.service.merchant.stats.amount;

import java.util.List;

import com.sanedge.domain.requests.merchant.statsbyid.MonthYearAmountMerchant;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.merchant.stats.amount.MerchantResponseMonthlyAmount;
import com.sanedge.domain.response.merchant.stats.amount.MerchantResponseYearlyAmount;

import io.smallrye.mutiny.Uni;

public interface MerchantAmountByIdService {
    Uni<ApiResponse<List<MerchantResponseMonthlyAmount>>> findMonthAmountById(MonthYearAmountMerchant req);

    Uni<ApiResponse<List<MerchantResponseYearlyAmount>>> findYearAmountById(MonthYearAmountMerchant req);
}
