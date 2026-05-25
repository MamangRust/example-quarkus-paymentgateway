package com.sanedge.service.withdraw;

import com.sanedge.domain.requests.withdraws.CreateWithdrawRequest;
import com.sanedge.domain.requests.withdraws.UpdateWithdrawRequest;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.withdraw.WithdrawResponse;
import com.sanedge.domain.response.withdraw.WithdrawResponseDeleteAt;

import io.smallrye.mutiny.Uni;

public interface WithdrawCommandService {
    Uni<ApiResponse<WithdrawResponse>> create(CreateWithdrawRequest req);

    Uni<ApiResponse<WithdrawResponse>> update(UpdateWithdrawRequest req);

    Uni<ApiResponse<WithdrawResponseDeleteAt>> trashed(Long withdrawId);

    Uni<ApiResponse<WithdrawResponseDeleteAt>> restore(Long withdrawId);

    Uni<ApiResponse<Boolean>> deletePermanent(Long withdrawId);

    Uni<ApiResponse<Boolean>> restoreAll();

    Uni<ApiResponse<Boolean>> deleteAll();
}
