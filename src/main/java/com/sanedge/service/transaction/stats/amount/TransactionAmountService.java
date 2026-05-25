package com.sanedge.service.transaction.stats.amount;

import java.util.List;

import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.transaction.stats.amount.TransactionMonthAmountResponse;
import com.sanedge.domain.response.transaction.stats.amount.TransactionYearlyAmountResponse;

import io.smallrye.mutiny.Uni;

public interface TransactionAmountService {
    Uni<ApiResponse<List<TransactionMonthAmountResponse>>> findMonthlyAmounts(Long year);

    Uni<ApiResponse<List<TransactionYearlyAmountResponse>>> findYearlyAmounts(Long year);
}
