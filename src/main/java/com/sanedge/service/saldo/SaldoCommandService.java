package com.sanedge.service.saldo;

import com.sanedge.domain.requests.saldo.CreateSaldoRequest;
import com.sanedge.domain.requests.saldo.UpdateSaldoRequest;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.saldo.SaldoResponse;
import com.sanedge.domain.response.saldo.SaldoResponseDeleteAt;

import io.smallrye.mutiny.Uni;

public interface SaldoCommandService {
    Uni<ApiResponse<SaldoResponse>> create(CreateSaldoRequest request);

    Uni<ApiResponse<SaldoResponse>> update(UpdateSaldoRequest request);

    Uni<ApiResponse<SaldoResponseDeleteAt>> trash(Long id);

    Uni<ApiResponse<SaldoResponseDeleteAt>> restore(Long id);

    Uni<ApiResponse<Boolean>> delete(Long id);

    Uni<ApiResponse<Boolean>> restoreAll();

    Uni<ApiResponse<Boolean>> deleteAll();
}
