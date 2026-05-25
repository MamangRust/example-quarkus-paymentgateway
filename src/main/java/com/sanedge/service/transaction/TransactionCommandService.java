package com.sanedge.service.transaction;

import com.sanedge.domain.requests.transaction.CreateTransactionRequest;
import com.sanedge.domain.requests.transaction.UpdateTransactionRequest;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.transaction.TransactionResponse;
import com.sanedge.domain.response.transaction.TransactionResponseDeleteAt;

import io.smallrye.mutiny.Uni;

public interface TransactionCommandService {
    Uni<ApiResponse<TransactionResponse>> create(String apiKey, CreateTransactionRequest req);

    Uni<ApiResponse<TransactionResponse>> update(String apiKey, UpdateTransactionRequest req);

    Uni<ApiResponse<TransactionResponseDeleteAt>> trashed(Long transactionId);

    Uni<ApiResponse<TransactionResponseDeleteAt>> restore(Long transactionId);

    Uni<ApiResponse<Boolean>> deletePermanent(Long transactionId);

    Uni<ApiResponse<Boolean>> restoreAll();

    Uni<ApiResponse<Boolean>> deleteAll();
}
