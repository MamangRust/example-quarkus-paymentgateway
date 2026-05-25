package com.sanedge.service.topup.stats.method;

import java.util.List;

import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.topup.stats.method.TopupMonthMethodResponse;
import com.sanedge.domain.response.topup.stats.method.TopupYearlyMethodResponse;

import io.smallrye.mutiny.Uni;

public interface TopupMethodService {
    Uni<ApiResponse<List<TopupMonthMethodResponse>>> findMonthlyMethods(Long year);

    Uni<ApiResponse<List<TopupYearlyMethodResponse>>> findYearlyMethods(Long year);
}
