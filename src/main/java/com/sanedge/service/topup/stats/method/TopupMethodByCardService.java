package com.sanedge.service.topup.stats.method;

import java.util.List;

import com.sanedge.domain.requests.topup.stats.YearMonthMethod;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.topup.stats.method.TopupMonthMethodResponse;
import com.sanedge.domain.response.topup.stats.method.TopupYearlyMethodResponse;

import io.smallrye.mutiny.Uni;

public interface TopupMethodByCardService {
    Uni<ApiResponse<List<TopupMonthMethodResponse>>> findMonthlyMethods(YearMonthMethod req);

    Uni<ApiResponse<List<TopupYearlyMethodResponse>>> findYearlyMethods(YearMonthMethod req);
}
