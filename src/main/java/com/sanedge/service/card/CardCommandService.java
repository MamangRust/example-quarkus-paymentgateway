package com.sanedge.service.card;

import com.sanedge.domain.requests.card.CreateCardRequest;
import com.sanedge.domain.requests.card.UpdateCardRequest;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.card.CardResponse;
import com.sanedge.domain.response.card.CardResponseDeleteAt;

import io.smallrye.mutiny.Uni;

public interface CardCommandService {
    Uni<ApiResponse<CardResponse>> createCard(CreateCardRequest req);
    Uni<ApiResponse<CardResponse>> updateCard(UpdateCardRequest req);
    Uni<ApiResponse<CardResponseDeleteAt>> trashCard(Long id);
    Uni<ApiResponse<CardResponseDeleteAt>> restoreCard(Long id);
    Uni<ApiResponse<Boolean>> deleteCard(Long id);
    Uni<ApiResponse<Boolean>> restoreAll();
    Uni<ApiResponse<Boolean>> deleteAll();
}
