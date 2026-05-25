package com.sanedge.service.merchant.stats.method;

import java.util.List;

import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.merchant.stats.method.MerchantResponseMonthlyPaymentMethod;
import com.sanedge.domain.response.merchant.stats.method.MerchantResponseYearlyPaymentMethod;

import io.smallrye.mutiny.Uni;

public interface MerchantMethodService {
    Uni<ApiResponse<List<MerchantResponseMonthlyPaymentMethod>>> findMonthMethod(Long year);

    Uni<ApiResponse<List<MerchantResponseYearlyPaymentMethod>>> findYearMethod(Long year);
}
