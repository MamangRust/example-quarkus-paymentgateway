package com.sanedge.service.transfer;

import java.util.List;

import com.sanedge.domain.requests.transfers.FindAllTransfers;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.api.ApiResponsePagination;
import com.sanedge.domain.response.transfer.TransferResponse;
import com.sanedge.domain.response.transfer.TransferResponseDeleteAt;

import io.smallrye.mutiny.Uni;

public interface TransferQueryService {
    Uni<ApiResponsePagination<List<TransferResponse>>> findAll(FindAllTransfers req);

    Uni<ApiResponse<TransferResponse>> findById(Long transferId);

    Uni<ApiResponsePagination<List<TransferResponseDeleteAt>>> findByActive(FindAllTransfers req);

    Uni<ApiResponsePagination<List<TransferResponseDeleteAt>>> findByTrashed(FindAllTransfers req);

    Uni<ApiResponse<List<TransferResponse>>> findByTransferFrom(String transferFrom);

    Uni<ApiResponse<List<TransferResponse>>> findByTransferTo(String transferTo);
}
