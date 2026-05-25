package com.sanedge.service.card.statsbycard;

import java.util.List;

import com.sanedge.domain.requests.card.MonthYearCardNumberCard;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.card.stats.amount.CardResponseMonthAmount;
import com.sanedge.domain.response.card.stats.amount.CardResponseYearAmount;

import io.smallrye.mutiny.Uni;

public interface CardTransferAmountByCardService {
    Uni<ApiResponse<List<CardResponseMonthAmount>>> findMonthAmountSender(MonthYearCardNumberCard req);
    Uni<ApiResponse<List<CardResponseYearAmount>>> findYearAmountSender(MonthYearCardNumberCard req);
    Uni<ApiResponse<List<CardResponseMonthAmount>>> findMonthAmountReceiver(MonthYearCardNumberCard req);
    Uni<ApiResponse<List<CardResponseYearAmount>>> findYearAmountReceiver(MonthYearCardNumberCard req);
}
