package com.sanedge.service.merchant.stats.totalamount;

import java.util.List;

import com.sanedge.domain.requests.merchant.statsbyapikey.MonthYearTotalAmountApiKey;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.merchant.stats.total_amount.MerchantResponseMonthlyTotalAmount;
import com.sanedge.domain.response.merchant.stats.total_amount.MerchantResponseYearlyTotalAmount;

import io.smallrye.mutiny.Uni;

public interface MerchantTotalAmountByApiKeyService {
    Uni<ApiResponse<List<MerchantResponseMonthlyTotalAmount>>> findMonthTotalAmountByApiKey(MonthYearTotalAmountApiKey req);

    Uni<ApiResponse<List<MerchantResponseYearlyTotalAmount>>> findYearTotalAmountByApiKey(MonthYearTotalAmountApiKey req);
}
