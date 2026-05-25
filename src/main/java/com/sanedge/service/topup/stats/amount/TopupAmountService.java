package com.sanedge.service.topup.stats.amount;

import java.util.List;

import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.topup.stats.amount.TopupMonthAmountResponse;
import com.sanedge.domain.response.topup.stats.amount.TopupYearlyAmountResponse;

import io.smallrye.mutiny.Uni;

public interface TopupAmountService {
    Uni<ApiResponse<List<TopupMonthAmountResponse>>> findMonthlyAmounts(Long year);

    Uni<ApiResponse<List<TopupYearlyAmountResponse>>> findYearlyAmounts(Long year);
}
