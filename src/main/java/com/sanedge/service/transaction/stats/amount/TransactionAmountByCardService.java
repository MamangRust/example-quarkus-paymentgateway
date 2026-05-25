package com.sanedge.service.transaction.stats.amount;

import java.util.List;

import com.sanedge.domain.requests.transaction.stats.MonthYearPaymentMethod;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.transaction.stats.amount.TransactionMonthAmountResponse;
import com.sanedge.domain.response.transaction.stats.amount.TransactionYearlyAmountResponse;

import io.smallrye.mutiny.Uni;

public interface TransactionAmountByCardService {
    Uni<ApiResponse<List<TransactionMonthAmountResponse>>> findMonthlyAmounts(MonthYearPaymentMethod req);

    Uni<ApiResponse<List<TransactionYearlyAmountResponse>>> findYearlyAmounts(MonthYearPaymentMethod req);
}
