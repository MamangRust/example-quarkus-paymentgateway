package com.sanedge.service.withdraw.stats.status;

import java.util.List;

import com.sanedge.domain.requests.withdraws.statsbycard.MonthStatusWithdrawCardNumber;
import com.sanedge.domain.requests.withdraws.statsbycard.YearStatusWithdrawCardNumber;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.withdraw.stats.status.WithdrawResponseMonthStatusFailed;
import com.sanedge.domain.response.withdraw.stats.status.WithdrawResponseMonthStatusSuccess;
import com.sanedge.domain.response.withdraw.stats.status.WithdrawResponseYearStatusFailed;
import com.sanedge.domain.response.withdraw.stats.status.WithdrawResponseYearStatusSuccess;

import io.smallrye.mutiny.Uni;

public interface WithdrawStatusByCardService {
    Uni<ApiResponse<List<WithdrawResponseMonthStatusSuccess>>> findMonthStatusSuccessByCard(
            MonthStatusWithdrawCardNumber req);

    Uni<ApiResponse<List<WithdrawResponseYearStatusSuccess>>> findYearlyStatusSuccessByCard(
            YearStatusWithdrawCardNumber req);

    Uni<ApiResponse<List<WithdrawResponseMonthStatusFailed>>> findMonthStatusFailedByCard(
            MonthStatusWithdrawCardNumber req);

    Uni<ApiResponse<List<WithdrawResponseYearStatusFailed>>> findYearlyStatusFailedByCard(
            YearStatusWithdrawCardNumber req);
}
