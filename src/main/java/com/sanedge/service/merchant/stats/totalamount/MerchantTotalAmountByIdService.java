package com.sanedge.service.merchant.stats.totalamount;

import java.util.List;

import com.sanedge.domain.requests.merchant.statsbyid.MonthYearTotalAmountMerchant;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.merchant.stats.total_amount.MerchantResponseMonthlyTotalAmount;
import com.sanedge.domain.response.merchant.stats.total_amount.MerchantResponseYearlyTotalAmount;

import io.smallrye.mutiny.Uni;

public interface MerchantTotalAmountByIdService {
    Uni<ApiResponse<List<MerchantResponseMonthlyTotalAmount>>> findMonthTotalAmountById(MonthYearTotalAmountMerchant req);

    Uni<ApiResponse<List<MerchantResponseYearlyTotalAmount>>> findYearTotalAmountById(MonthYearTotalAmountMerchant req);
}
