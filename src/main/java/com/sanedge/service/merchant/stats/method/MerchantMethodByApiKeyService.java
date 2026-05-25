package com.sanedge.service.merchant.stats.method;

import java.util.List;

import com.sanedge.domain.requests.merchant.statsbyapikey.MonthYearPaymentMethodApiKey;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.merchant.stats.method.MerchantResponseMonthlyPaymentMethod;
import com.sanedge.domain.response.merchant.stats.method.MerchantResponseYearlyPaymentMethod;

import io.smallrye.mutiny.Uni;

public interface MerchantMethodByApiKeyService {
    Uni<ApiResponse<List<MerchantResponseMonthlyPaymentMethod>>> findMonthMethod(MonthYearPaymentMethodApiKey req);

    Uni<ApiResponse<List<MerchantResponseYearlyPaymentMethod>>> findYearMethod(MonthYearPaymentMethodApiKey req);
}
