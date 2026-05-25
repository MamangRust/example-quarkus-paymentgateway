package com.sanedge.service.transaction;

import java.util.List;

import com.sanedge.domain.requests.transaction.FindAllTransactionCardNumber;
import com.sanedge.domain.requests.transaction.FindAllTransactions;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.api.ApiResponsePagination;
import com.sanedge.domain.response.transaction.TransactionResponse;
import com.sanedge.domain.response.transaction.TransactionResponseDeleteAt;

import io.smallrye.mutiny.Uni;

public interface TransactionQueryService {
    Uni<ApiResponsePagination<List<TransactionResponse>>> findAll(FindAllTransactions req);

    Uni<ApiResponsePagination<List<TransactionResponse>>> findAllByCardNumber(FindAllTransactionCardNumber req);

    Uni<ApiResponsePagination<List<TransactionResponseDeleteAt>>> findByActive(FindAllTransactions req);

    Uni<ApiResponsePagination<List<TransactionResponseDeleteAt>>> findByTrashed(FindAllTransactions req);

    Uni<ApiResponse<TransactionResponse>> findById(Long transactionId);

    Uni<ApiResponse<List<TransactionResponse>>> findByMerchantId(Long merchantId);
}
