package com.sanedge.service.transfer.stats.amount;

import java.util.List;

import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.transfer.stats.amount.TransferMonthAmountResponse;
import com.sanedge.domain.response.transfer.stats.amount.TransferYearAmountResponse;

import io.smallrye.mutiny.Uni;

public interface TransferAmountService {
    Uni<ApiResponse<List<TransferMonthAmountResponse>>> findMonthlyAmounts(Long year);

    Uni<ApiResponse<List<TransferYearAmountResponse>>> findYearlyAmounts(Long year);
}
