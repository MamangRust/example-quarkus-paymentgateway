package com.sanedge.service.merchant.stats.amount;

import java.util.List;

import com.sanedge.domain.requests.merchant.statsbyapikey.MonthYearAmountApiKey;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.merchant.stats.amount.MerchantResponseMonthlyAmount;
import com.sanedge.domain.response.merchant.stats.amount.MerchantResponseYearlyAmount;

import io.smallrye.mutiny.Uni;

public interface MerchantAmountByApiKeyService {
    Uni<ApiResponse<List<MerchantResponseMonthlyAmount>>> findMonthAmountByApiKey(MonthYearAmountApiKey req);

    Uni<ApiResponse<List<MerchantResponseYearlyAmount>>> findYearAmountByApiKey(MonthYearAmountApiKey req);
}
