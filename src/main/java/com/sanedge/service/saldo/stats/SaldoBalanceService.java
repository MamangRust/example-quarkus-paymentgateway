package com.sanedge.service.saldo.stats;

import java.util.List;

import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.saldo.stats.balance.SaldoMonthBalanceResponse;
import com.sanedge.domain.response.saldo.stats.balance.SaldoYearBalanceResponse;

import io.smallrye.mutiny.Uni;

public interface SaldoBalanceService {
    Uni<ApiResponse<List<SaldoMonthBalanceResponse>>> getMonthBalance(Long year);

    Uni<ApiResponse<List<SaldoYearBalanceResponse>>> getYearBalance(Long year);
}
