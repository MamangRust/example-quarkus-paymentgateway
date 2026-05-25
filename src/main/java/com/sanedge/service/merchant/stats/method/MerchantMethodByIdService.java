package com.sanedge.service.merchant.stats.method;

import java.util.List;

import com.sanedge.domain.requests.merchant.statsbyid.MonthYearPaymentMethodMerchant;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.merchant.stats.method.MerchantResponseMonthlyPaymentMethod;
import com.sanedge.domain.response.merchant.stats.method.MerchantResponseYearlyPaymentMethod;

import io.smallrye.mutiny.Uni;

public interface MerchantMethodByIdService {
    Uni<ApiResponse<List<MerchantResponseMonthlyPaymentMethod>>> findMonthMethodById(MonthYearPaymentMethodMerchant req);

    Uni<ApiResponse<List<MerchantResponseYearlyPaymentMethod>>> findYearMethodById(MonthYearPaymentMethodMerchant req);
}
