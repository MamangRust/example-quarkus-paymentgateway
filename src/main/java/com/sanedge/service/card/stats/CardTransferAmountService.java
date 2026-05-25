package com.sanedge.service.card.stats;

import java.util.List;

import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.card.stats.amount.CardResponseMonthAmount;
import com.sanedge.domain.response.card.stats.amount.CardResponseYearAmount;

import io.smallrye.mutiny.Uni;

public interface CardTransferAmountService {
    Uni<ApiResponse<List<CardResponseMonthAmount>>> findMonthAmountSender(Long year);
    Uni<ApiResponse<List<CardResponseYearAmount>>> findYearAmountSender(Long year);
    Uni<ApiResponse<List<CardResponseMonthAmount>>> findMonthAmountReceiver(Long year);
    Uni<ApiResponse<List<CardResponseYearAmount>>> findYearAmountReceiver(Long year);
}
