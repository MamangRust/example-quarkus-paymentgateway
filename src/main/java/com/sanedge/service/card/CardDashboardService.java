package com.sanedge.service.card;

import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.card.dashboard.CardDashboard;
import com.sanedge.domain.response.card.dashboard.CardDashboardCard;

import io.smallrye.mutiny.Uni;

public interface CardDashboardService {
    Uni<ApiResponse<CardDashboard>> dashboard();
    Uni<ApiResponse<CardDashboardCard>> dashboardByCard(String cardNumber);
}
