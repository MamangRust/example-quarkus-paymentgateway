package com.sanedge.service.withdraw.stats.amount;

import java.util.List;

import com.sanedge.domain.requests.withdraws.statsbycard.YearMonthCardNumber;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.withdraw.stats.amount.WithdrawMonthlyAmountResponse;
import com.sanedge.domain.response.withdraw.stats.amount.WithdrawYearlyAmountResponse;

import io.smallrye.mutiny.Uni;

public interface WithdrawAmountByCardService {
    Uni<ApiResponse<List<WithdrawMonthlyAmountResponse>>> findMonthlyByCardNumber(YearMonthCardNumber req);

    Uni<ApiResponse<List<WithdrawYearlyAmountResponse>>> findYearlyByCardNumber(YearMonthCardNumber req);
}
