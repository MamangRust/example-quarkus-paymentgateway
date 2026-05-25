package com.sanedge.service.topup;

import com.sanedge.domain.requests.topup.CreateTopupRequest;
import com.sanedge.domain.requests.topup.UpdateTopupRequest;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.topup.TopupResponse;
import com.sanedge.domain.response.topup.TopupResponseDeleteAt;

import io.smallrye.mutiny.Uni;

public interface TopupCommandService {
    Uni<ApiResponse<TopupResponse>> create(CreateTopupRequest req);

    Uni<ApiResponse<TopupResponse>> update(UpdateTopupRequest req);

    Uni<ApiResponse<TopupResponseDeleteAt>> trashed(Long topupId);

    Uni<ApiResponse<TopupResponseDeleteAt>> restore(Long topupId);

    Uni<ApiResponse<Boolean>> deletePermanent(Long topupId);

    Uni<ApiResponse<Boolean>> restoreAll();

    Uni<ApiResponse<Boolean>> deleteAll();
}
