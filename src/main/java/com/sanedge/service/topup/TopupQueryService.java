package com.sanedge.service.topup;

import java.util.List;

import com.sanedge.domain.requests.topup.FindAllTopups;
import com.sanedge.domain.requests.topup.FindAllTopupsByCardNumber;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.api.ApiResponsePagination;
import com.sanedge.domain.response.topup.TopupResponse;
import com.sanedge.domain.response.topup.TopupResponseDeleteAt;

import io.smallrye.mutiny.Uni;

public interface TopupQueryService {
    Uni<ApiResponsePagination<List<TopupResponse>>> findAll(FindAllTopups req);

    Uni<ApiResponsePagination<List<TopupResponse>>> findAllByCardNumber(FindAllTopupsByCardNumber req);

    Uni<ApiResponsePagination<List<TopupResponseDeleteAt>>> findActive(FindAllTopups req);

    Uni<ApiResponsePagination<List<TopupResponseDeleteAt>>> findTrashed(FindAllTopups req);

    Uni<ApiResponse<List<TopupResponse>>> findByCard(String cardNumber);

    Uni<ApiResponse<TopupResponse>> findById(Long topupId);
}
