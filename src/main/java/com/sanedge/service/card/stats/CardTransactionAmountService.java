package com.sanedge.service.card.stats;

import java.util.List;

import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.card.stats.amount.CardResponseMonthAmount;
import com.sanedge.domain.response.card.stats.amount.CardResponseYearAmount;

import io.smallrye.mutiny.Uni;

public interface CardTransactionAmountService {
    Uni<ApiResponse<List<CardResponseMonthAmount>>> findMonthAmount(Long year);
    Uni<ApiResponse<List<CardResponseYearAmount>>> findYearAmount(Long year);
}
