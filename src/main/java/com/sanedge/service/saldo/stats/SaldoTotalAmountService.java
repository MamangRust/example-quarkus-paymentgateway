package com.sanedge.service.saldo.stats;

import java.util.List;

import com.sanedge.domain.requests.saldo.MonthTotalSaldoBalance;
import com.sanedge.domain.response.api.ApiResponse;
import com.sanedge.domain.response.saldo.stats.total_balance.SaldoMonthTotalBalanceResponse;
import com.sanedge.domain.response.saldo.stats.total_balance.SaldoYearTotalBalanceResponse;

import io.smallrye.mutiny.Uni;

public interface SaldoTotalAmountService {
    Uni<ApiResponse<List<SaldoMonthTotalBalanceResponse>>> findMonthTotalBalance(MonthTotalSaldoBalance req);

    Uni<ApiResponse<List<SaldoYearTotalBalanceResponse>>> findYearTotalBalance(Long year);
}
