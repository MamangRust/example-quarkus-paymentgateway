package com.sanedge.service.withdraw.stats.status;

import java.util.List;

import com.sanedge.domain.requests.withdraws.MonthStatusWithdraw;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.withdraw.stats.status.WithdrawResponseMonthStatusFailed;
import com.sanedge.domain.response.withdraw.stats.status.WithdrawResponseMonthStatusSuccess;
import com.sanedge.domain.response.withdraw.stats.status.WithdrawResponseYearStatusFailed;
import com.sanedge.domain.response.withdraw.stats.status.WithdrawResponseYearStatusSuccess;

import io.smallrye.mutiny.Uni;

public interface WithdrawStatusService {
    Uni<ApiResponse<List<WithdrawResponseMonthStatusSuccess>>> findMonthStatusSuccess(MonthStatusWithdraw req);

    Uni<ApiResponse<List<WithdrawResponseYearStatusSuccess>>> findYearlyStatusSuccess(Long year);

    Uni<ApiResponse<List<WithdrawResponseMonthStatusFailed>>> findMonthStatusFailed(MonthStatusWithdraw req);

    Uni<ApiResponse<List<WithdrawResponseYearStatusFailed>>> findYearlyStatusFailed(Long year);
}
