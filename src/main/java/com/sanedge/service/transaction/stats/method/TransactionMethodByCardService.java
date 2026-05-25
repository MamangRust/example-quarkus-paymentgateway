package com.sanedge.service.transaction.stats.method;

import java.util.List;

import com.sanedge.domain.requests.transaction.stats.MonthYearPaymentMethod;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.transaction.stats.method.TransactionMonthMethodResponse;
import com.sanedge.domain.response.transaction.stats.method.TransactionYearMethodResponse;

import io.smallrye.mutiny.Uni;

public interface TransactionMethodByCardService {
    Uni<ApiResponse<List<TransactionMonthMethodResponse>>> findMonthlyMethod(MonthYearPaymentMethod req);

    Uni<ApiResponse<List<TransactionYearMethodResponse>>> findYearlyMethod(MonthYearPaymentMethod req);
}
