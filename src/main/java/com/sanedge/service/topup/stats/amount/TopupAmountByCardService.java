package com.sanedge.service.topup.stats.amount;

import java.util.List;

import com.sanedge.domain.requests.topup.stats.YearMonthMethod;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.topup.stats.amount.TopupMonthAmountResponse;
import com.sanedge.domain.response.topup.stats.amount.TopupYearlyAmountResponse;

import io.smallrye.mutiny.Uni;

public interface TopupAmountByCardService {
    Uni<ApiResponse<List<TopupMonthAmountResponse>>> findMonthlyAmounts(YearMonthMethod req);

    Uni<ApiResponse<List<TopupYearlyAmountResponse>>> findYearlyAmounts(YearMonthMethod req);
}
