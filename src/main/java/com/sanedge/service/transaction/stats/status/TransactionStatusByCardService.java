package com.sanedge.service.transaction.stats.status;

import java.util.List;

import com.sanedge.domain.requests.transaction.statsbycard.MonthStatusTransactionCardNumber;
import com.sanedge.domain.requests.transaction.statsbycard.YearStatusTransactionCardNumber;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.transaction.stats.status.TransactionResponseMonthStatusFailed;
import com.sanedge.domain.response.transaction.stats.status.TransactionResponseMonthStatusSuccess;
import com.sanedge.domain.response.transaction.stats.status.TransactionResponseYearStatusFailed;
import com.sanedge.domain.response.transaction.stats.status.TransactionResponseYearStatusSuccess;

import io.smallrye.mutiny.Uni;

public interface TransactionStatusByCardService {
    Uni<ApiResponse<List<TransactionResponseMonthStatusSuccess>>> findMonthStatusSuccess(MonthStatusTransactionCardNumber req);

    Uni<ApiResponse<List<TransactionResponseYearStatusSuccess>>> findYearlyStatusSuccess(YearStatusTransactionCardNumber req);

    Uni<ApiResponse<List<TransactionResponseMonthStatusFailed>>> findMonthStatusFailed(MonthStatusTransactionCardNumber req);

    Uni<ApiResponse<List<TransactionResponseYearStatusFailed>>> findYearlyStatusFailed(YearStatusTransactionCardNumber req);
}
