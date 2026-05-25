package com.sanedge.service.withdraw.stats.amount;

import java.util.List;

import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.withdraw.stats.amount.WithdrawMonthlyAmountResponse;
import com.sanedge.domain.response.withdraw.stats.amount.WithdrawYearlyAmountResponse;

import io.smallrye.mutiny.Uni;

public interface WithdrawAmountService {
    Uni<ApiResponse<List<WithdrawMonthlyAmountResponse>>> findMonthlyWithdraws(Long year);

    Uni<ApiResponse<List<WithdrawYearlyAmountResponse>>> findYearlyWithdraws(Long year);
}
