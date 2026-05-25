package com.sanedge.service.saldo;

import java.util.List;

import com.sanedge.domain.requests.saldo.FindAllSaldos;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.api.ApiResponsePagination;
import com.sanedge.domain.response.saldo.SaldoResponse;
import com.sanedge.domain.response.saldo.SaldoResponseDeleteAt;

import io.smallrye.mutiny.Uni;

public interface SaldoQueryService {
    Uni<ApiResponsePagination<List<SaldoResponse>>> findAll(FindAllSaldos req);

    Uni<ApiResponsePagination<List<SaldoResponseDeleteAt>>> findActive(FindAllSaldos req);

    Uni<ApiResponsePagination<List<SaldoResponseDeleteAt>>> findTrashed(FindAllSaldos req);

    Uni<ApiResponse<SaldoResponse>> findByCard(String cardNumber);

    Uni<ApiResponse<SaldoResponse>> findById(Long id);
}
