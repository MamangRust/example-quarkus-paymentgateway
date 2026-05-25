package com.sanedge.service.card.statsbycard;

import java.util.List;

import com.sanedge.domain.requests.card.MonthYearCardNumberCard;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.card.stats.balance.CardResponseMonthBalance;
import com.sanedge.domain.response.card.stats.balance.CardResponseYearBalance;

import io.smallrye.mutiny.Uni;

public interface CardBalanceByCardService {
    Uni<ApiResponse<List<CardResponseMonthBalance>>> findMonthBalanceByCard(MonthYearCardNumberCard req);
    Uni<ApiResponse<List<CardResponseYearBalance>>> findYearBalanceByCard(MonthYearCardNumberCard req);
}
