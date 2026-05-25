package com.sanedge.service.topup.stats.status;

import java.util.List;

import com.sanedge.domain.requests.topup.statsbycard.MonthTopupStatusCardNumber;
import com.sanedge.domain.requests.topup.statsbycard.YearTopupStatusCardNumber;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.topup.stats.status.TopupResponseMonthStatusFailed;
import com.sanedge.domain.response.topup.stats.status.TopupResponseMonthStatusSuccess;
import com.sanedge.domain.response.topup.stats.status.TopupResponseYearStatusFailed;
import com.sanedge.domain.response.topup.stats.status.TopupResponseYearStatusSuccess;

import io.smallrye.mutiny.Uni;

public interface TopupStatusByCardService {
    Uni<ApiResponse<List<TopupResponseMonthStatusSuccess>>> findMonthStatusSuccess(MonthTopupStatusCardNumber req);

    Uni<ApiResponse<List<TopupResponseYearStatusSuccess>>> findYearlyStatusSuccess(YearTopupStatusCardNumber req);

    Uni<ApiResponse<List<TopupResponseMonthStatusFailed>>> findMonthStatusFailed(MonthTopupStatusCardNumber req);

    Uni<ApiResponse<List<TopupResponseYearStatusFailed>>> findYearlyStatusFailed(YearTopupStatusCardNumber req);
}
