package com.sanedge.service.transfer;

import com.sanedge.domain.requests.transfers.CreateTransferRequest;
import com.sanedge.domain.requests.transfers.UpdateTransferRequest;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.transfer.TransferResponse;
import com.sanedge.domain.response.transfer.TransferResponseDeleteAt;

import io.smallrye.mutiny.Uni;

public interface TransferCommandService {
    Uni<ApiResponse<TransferResponse>> create(CreateTransferRequest req);

    Uni<ApiResponse<TransferResponse>> update(UpdateTransferRequest req);

    Uni<ApiResponse<TransferResponseDeleteAt>> trashed(Long transferId);

    Uni<ApiResponse<TransferResponseDeleteAt>> restore(Long transferId);

    Uni<ApiResponse<Boolean>> deletePermanent(Long transferId);

    Uni<ApiResponse<Boolean>> restoreAll();

    Uni<ApiResponse<Boolean>> deleteAll();
}
