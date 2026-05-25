package com.sanedge.service.transfer.stats.status;

import java.util.List;

import com.sanedge.domain.requests.transfers.stats.MonthStatusTransfer;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.transfer.stats.status.TransferResponseMonthStatusFailed;
import com.sanedge.domain.response.transfer.stats.status.TransferResponseMonthStatusSuccess;
import com.sanedge.domain.response.transfer.stats.status.TransferResponseYearStatusFailed;
import com.sanedge.domain.response.transfer.stats.status.TransferResponseYearStatusSuccess;

import io.smallrye.mutiny.Uni;

public interface TransferStatusService {
    Uni<ApiResponse<List<TransferResponseMonthStatusSuccess>>> findMonthStatusSuccess(MonthStatusTransfer req);

    Uni<ApiResponse<List<TransferResponseMonthStatusFailed>>> findMonthStatusFailed(MonthStatusTransfer req);

    Uni<ApiResponse<List<TransferResponseYearStatusSuccess>>> findYearlyStatusSuccess(Long year);

    Uni<ApiResponse<List<TransferResponseYearStatusFailed>>> findYearlyStatusFailed(Long year);
}
