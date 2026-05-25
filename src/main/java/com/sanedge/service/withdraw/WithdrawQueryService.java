package com.sanedge.service.withdraw;

import java.util.List;

import com.sanedge.domain.requests.withdraws.FindAllWithdrawCardNumber;
import com.sanedge.domain.requests.withdraws.FindAllWithdraws;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.api.ApiResponsePagination;
import com.sanedge.domain.response.withdraw.WithdrawResponse;
import com.sanedge.domain.response.withdraw.WithdrawResponseDeleteAt;

import io.smallrye.mutiny.Uni;

public interface WithdrawQueryService {
    Uni<ApiResponsePagination<List<WithdrawResponse>>> findAll(FindAllWithdraws req);

    Uni<ApiResponsePagination<List<WithdrawResponse>>> findAllByCardNumber(FindAllWithdrawCardNumber req);

    Uni<ApiResponse<WithdrawResponse>> findById(Long withdrawId);

    Uni<ApiResponse<List<WithdrawResponse>>> findByCard(String cardNumber);

    Uni<ApiResponsePagination<List<WithdrawResponseDeleteAt>>> findByActive(FindAllWithdraws req);

    Uni<ApiResponsePagination<List<WithdrawResponseDeleteAt>>> findByTrashed(FindAllWithdraws req);
}
