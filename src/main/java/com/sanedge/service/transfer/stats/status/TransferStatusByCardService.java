package com.sanedge.service.transfer.stats.status;

import java.util.List;

import com.sanedge.domain.requests.transfers.statsbycard.MonthStatusTransferCardNumber;
import com.sanedge.domain.requests.transfers.statsbycard.YearStatusTransferCardNumber;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.transfer.stats.status.TransferResponseMonthStatusFailed;
import com.sanedge.domain.response.transfer.stats.status.TransferResponseMonthStatusSuccess;
import com.sanedge.domain.response.transfer.stats.status.TransferResponseYearStatusFailed;
import com.sanedge.domain.response.transfer.stats.status.TransferResponseYearStatusSuccess;

import io.smallrye.mutiny.Uni;

public interface TransferStatusByCardService {
    Uni<ApiResponse<List<TransferResponseMonthStatusSuccess>>> findMonthStatusSuccessByCard(MonthStatusTransferCardNumber req);

    Uni<ApiResponse<List<TransferResponseYearStatusSuccess>>> findYearlyStatusSuccessByCard(YearStatusTransferCardNumber req);

    Uni<ApiResponse<List<TransferResponseMonthStatusFailed>>> findMonthStatusFailedByCard(MonthStatusTransferCardNumber req);

    Uni<ApiResponse<List<TransferResponseYearStatusFailed>>> findYearlyStatusFailedByCard(YearStatusTransferCardNumber req);
}
