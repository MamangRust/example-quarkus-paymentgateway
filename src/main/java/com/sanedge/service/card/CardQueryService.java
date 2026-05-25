package com.sanedge.service.card;

import java.util.List;

import com.sanedge.domain.requests.card.FindAllCards;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.api.ApiResponsePagination;
import com.sanedge.domain.response.card.CardResponse;
import com.sanedge.domain.response.card.CardResponseDeleteAt;

import io.smallrye.mutiny.Uni;

public interface CardQueryService {
    Uni<ApiResponsePagination<List<CardResponse>>> findAll(FindAllCards req);
    Uni<ApiResponsePagination<List<CardResponseDeleteAt>>> findByActive(FindAllCards req);
    Uni<ApiResponsePagination<List<CardResponseDeleteAt>>> findByTrashed(FindAllCards req);
    Uni<ApiResponse<CardResponse>> findById(Long cardId);
    Uni<ApiResponse<CardResponse>> findByUserId(Long userId);
    Uni<ApiResponse<CardResponse>> findByCardNumber(String cardNumber);
}
