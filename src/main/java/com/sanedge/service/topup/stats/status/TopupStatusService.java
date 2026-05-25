package com.sanedge.service.topup.stats.status;

import java.util.List;

import com.sanedge.domain.requests.topup.stats.MonthTopupStatus;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.topup.stats.status.TopupResponseMonthStatusFailed;
import com.sanedge.domain.response.topup.stats.status.TopupResponseMonthStatusSuccess;
import com.sanedge.domain.response.topup.stats.status.TopupResponseYearStatusFailed;
import com.sanedge.domain.response.topup.stats.status.TopupResponseYearStatusSuccess;

import io.smallrye.mutiny.Uni;

public interface TopupStatusService {
    Uni<ApiResponse<List<TopupResponseMonthStatusSuccess>>> findMonthStatusSuccess(MonthTopupStatus req);

    Uni<ApiResponse<List<TopupResponseYearStatusSuccess>>> findYearlyStatusSuccess(Long year);

    Uni<ApiResponse<List<TopupResponseMonthStatusFailed>>> findMonthStatusFailed(MonthTopupStatus req);

    Uni<ApiResponse<List<TopupResponseYearStatusFailed>>> findYearlyStatusFailed(Long year);
}
