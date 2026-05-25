package com.sanedge.service.transaction.stats.status;

import java.util.List;

import com.sanedge.domain.requests.transaction.stats.MonthStatusTransaction;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.transaction.stats.status.TransactionResponseMonthStatusFailed;
import com.sanedge.domain.response.transaction.stats.status.TransactionResponseMonthStatusSuccess;
import com.sanedge.domain.response.transaction.stats.status.TransactionResponseYearStatusFailed;
import com.sanedge.domain.response.transaction.stats.status.TransactionResponseYearStatusSuccess;

import io.smallrye.mutiny.Uni;

public interface TransactionStatusService {
    Uni<ApiResponse<List<TransactionResponseMonthStatusSuccess>>> findMonthStatusSuccess(MonthStatusTransaction req);

    Uni<ApiResponse<List<TransactionResponseYearStatusSuccess>>> findYearlyStatusSuccess(Long year);

    Uni<ApiResponse<List<TransactionResponseMonthStatusFailed>>> findMonthStatusFailed(MonthStatusTransaction req);

    Uni<ApiResponse<List<TransactionResponseYearStatusFailed>>> findYearlyStatusFailed(Long year);
}
