package com.sanedge.service.merchant;

import java.util.List;

import com.sanedge.domain.requests.merchant.FindAllMerchants;
import com.sanedge.domain.requests.merchant.transactions.FindAllMerchantTransactionsByApiKey;
import com.sanedge.domain.requests.merchant.transactions.FindAllMerchantTransactionsById;
import com.sanedge.domain.response.api.ApiResponsePagination;
import com.sanedge.domain.response.merchant.MerchantTransactionResponse;

import io.smallrye.mutiny.Uni;

public interface MerchantTransactionService {
    Uni<ApiResponsePagination<List<MerchantTransactionResponse>>> findAll(FindAllMerchants req);

    Uni<ApiResponsePagination<List<MerchantTransactionResponse>>> findById(FindAllMerchantTransactionsById req);

    Uni<ApiResponsePagination<List<MerchantTransactionResponse>>> findByApiKey(FindAllMerchantTransactionsByApiKey req);
}
