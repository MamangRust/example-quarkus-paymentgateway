package com.sanedge.service.card.stats;

import java.util.List;

import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.card.stats.balance.CardResponseMonthBalance;
import com.sanedge.domain.response.card.stats.balance.CardResponseYearBalance;

import io.smallrye.mutiny.Uni;

public interface CardBalanceService {
    Uni<ApiResponse<List<CardResponseMonthBalance>>> findMonthBalance(Long year);
    Uni<ApiResponse<List<CardResponseYearBalance>>> findYearBalance(Long year);
}
