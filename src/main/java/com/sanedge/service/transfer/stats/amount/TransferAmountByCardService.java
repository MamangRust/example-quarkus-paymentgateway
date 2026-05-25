package com.sanedge.service.transfer.stats.amount;

import java.util.List;

import com.sanedge.domain.requests.transfers.statsbycard.MonthYearCardNumber;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.transfer.stats.amount.TransferMonthAmountResponse;
import com.sanedge.domain.response.transfer.stats.amount.TransferYearAmountResponse;

import io.smallrye.mutiny.Uni;

public interface TransferAmountByCardService {
    Uni<ApiResponse<List<TransferMonthAmountResponse>>> findMonthlyAmountsBySender(MonthYearCardNumber req);

    Uni<ApiResponse<List<TransferMonthAmountResponse>>> findMonthlyAmountsByReceiver(MonthYearCardNumber req);

    Uni<ApiResponse<List<TransferYearAmountResponse>>> findYearlyAmountsBySender(MonthYearCardNumber req);

    Uni<ApiResponse<List<TransferYearAmountResponse>>> findYearlyAmountsByReceiver(MonthYearCardNumber req);
}
