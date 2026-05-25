package com.sanedge.controller;

import com.sanedge.domain.requests.merchant.CreateMerchantRequest;
import com.sanedge.domain.requests.merchant.FindAllMerchants;
import com.sanedge.domain.requests.merchant.UpdateMerchantRequest;
import com.sanedge.domain.requests.merchant.statsbyapikey.MonthYearAmountApiKey;
import com.sanedge.domain.requests.merchant.statsbyapikey.MonthYearPaymentMethodApiKey;
import com.sanedge.domain.requests.merchant.statsbyapikey.MonthYearTotalAmountApiKey;
import com.sanedge.domain.requests.merchant.statsbyid.MonthYearAmountMerchant;
import com.sanedge.domain.requests.merchant.statsbyid.MonthYearPaymentMethodMerchant;
import com.sanedge.domain.requests.merchant.statsbyid.MonthYearTotalAmountMerchant;
import com.sanedge.domain.requests.merchant.transactions.FindAllMerchantTransactionsByApiKey;
import com.sanedge.domain.requests.merchant.transactions.FindAllMerchantTransactionsById;
import com.sanedge.service.merchant.MerchantCommandService;
import com.sanedge.service.merchant.MerchantQueryService;
import com.sanedge.service.merchant.MerchantTransactionService;
import com.sanedge.service.merchant.stats.amount.MerchantAmountByApiKeyService;
import com.sanedge.service.merchant.stats.amount.MerchantAmountByIdService;
import com.sanedge.service.merchant.stats.amount.MerchantAmountService;
import com.sanedge.service.merchant.stats.method.MerchantMethodByApiKeyService;
import com.sanedge.service.merchant.stats.method.MerchantMethodByIdService;
import com.sanedge.service.merchant.stats.method.MerchantMethodService;
import com.sanedge.service.merchant.stats.totalamount.MerchantTotalAmountByApiKeyService;
import com.sanedge.service.merchant.stats.totalamount.MerchantTotalAmountByIdService;
import com.sanedge.service.merchant.stats.totalamount.MerchantTotalAmountService;

import io.smallrye.mutiny.Uni;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.BeanParam;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/merchants")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class MerchantController {

    @Inject
    MerchantQueryService merchantQueryService;

    @Inject
    MerchantCommandService merchantCommandService;

    @Inject
    MerchantTransactionService merchantTransactionService;

    @Inject
    MerchantAmountService merchantAmountService;

    @Inject
    MerchantMethodService merchantMethodService;

    @Inject
    MerchantTotalAmountService merchantTotalAmountService;

    @Inject
    MerchantAmountByIdService merchantAmountByIdService;

    @Inject
    MerchantMethodByIdService merchantMethodByIdService;

    @Inject
    MerchantTotalAmountByIdService merchantTotalAmountByIdService;

    @Inject
    MerchantAmountByApiKeyService merchantAmountByApiKeyService;

    @Inject
    MerchantMethodByApiKeyService merchantMethodByApiKeyService;

    @Inject
    MerchantTotalAmountByApiKeyService merchantTotalAmountByApiKeyService;

    @GET
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findAllMerchants(@Valid @BeanParam FindAllMerchants req) {
        return merchantQueryService.findAll(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/active")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findActiveMerchants(@Valid @BeanParam FindAllMerchants req) {
        return merchantQueryService.findByActive(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/trashed")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findTrashedMerchants(@Valid @BeanParam FindAllMerchants req) {
        return merchantQueryService.findByTrashed(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/{id}")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF", "ROLE_USER" })
    public Uni<Response> findMerchantById(@PathParam("id") Long id) {
        return merchantQueryService.findById(id)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/by-api-key")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findMerchantByApiKey(@QueryParam("apiKey") String apiKey) {
        return merchantQueryService.findByApiKey(apiKey)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/by-user/{userId}")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF", "ROLE_USER" })
    public Uni<Response> findMerchantByUserId(@PathParam("userId") Long userId) {
        return merchantQueryService.findByUserId(userId)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/create")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> createMerchant(@Valid CreateMerchantRequest req) {
        return merchantCommandService.createMerchant(req)
                .map(response -> Response.status(Response.Status.CREATED).entity(response).build());
    }

    @POST
    @Path("/update")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> updateMerchant(@Valid UpdateMerchantRequest req) {
        return merchantCommandService.updateMerchant(req)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/trash/{id}")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> trashMerchant(@PathParam("id") Long id) {
        return merchantCommandService.trashMerchant(id)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/restore/{id}")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> restoreMerchant(@PathParam("id") Long id) {
        return merchantCommandService.restoreMerchant(id)
                .map(response -> Response.ok(response).build());
    }

    @DELETE
    @Path("/{id}")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> deleteMerchant(@PathParam("id") Long id) {
        return merchantCommandService.deleteMerchant(id)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/restore-all")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> restoreAllMerchants() {
        return merchantCommandService.restoreAll()
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/delete-all")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> deleteAllMerchants() {
        return merchantCommandService.deleteAll()
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/transactions")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findAllTransactions(@Valid @BeanParam FindAllMerchants req) {
        return merchantTransactionService.findAll(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/transactions/by-id")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findTransactionsById(@Valid @BeanParam FindAllMerchantTransactionsById req) {
        return merchantTransactionService.findById(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/transactions/by-api-key")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findTransactionsByApiKey(@Valid @BeanParam FindAllMerchantTransactionsByApiKey req) {
        return merchantTransactionService.findByApiKey(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/amount/monthly")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getMonthlyAmount(@QueryParam("year") Long year) {
        return merchantAmountService.findMonthAmount(year)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/amount/yearly")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getYearlyAmount(@QueryParam("year") Long year) {
        return merchantAmountService.findYearAmount(year)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/amount/by-id")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getMonthlyAmountById(@Valid @BeanParam MonthYearAmountMerchant req) {
        return merchantAmountByIdService.findMonthAmountById(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/amount/yearly/by-id")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getYearlyAmountById(@Valid @BeanParam MonthYearAmountMerchant req) {
        return merchantAmountByIdService.findYearAmountById(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/amount/by-api-key")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getMonthlyAmountByApiKey(@Valid @BeanParam MonthYearAmountApiKey req) {
        return merchantAmountByApiKeyService.findMonthAmountByApiKey(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/amount/yearly/by-api-key")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getYearlyAmountByApiKey(@Valid @BeanParam MonthYearAmountApiKey req) {
        return merchantAmountByApiKeyService.findYearAmountByApiKey(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/method/monthly")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getMonthlyMethod(@QueryParam("year") Long year) {
        return merchantMethodService.findMonthMethod(year)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/method/yearly")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getYearlyMethod(@QueryParam("year") Long year) {
        return merchantMethodService.findYearMethod(year)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/method/monthly/by-id")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getMonthlyMethodById(@Valid @BeanParam MonthYearPaymentMethodMerchant req) {
        return merchantMethodByIdService.findMonthMethodById(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/method/yearly/by-id")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getYearlyMethodById(@Valid @BeanParam MonthYearPaymentMethodMerchant req) {
        return merchantMethodByIdService.findYearMethodById(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/method/monthly/by-api-key")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getMonthlyMethodByApiKey(@Valid @BeanParam MonthYearPaymentMethodApiKey req) {
        return merchantMethodByApiKeyService.findMonthMethod(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/method/yearly/by-api-key")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getYearlyMethodByApiKey(@Valid @BeanParam MonthYearPaymentMethodApiKey req) {
        return merchantMethodByApiKeyService.findYearMethod(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/total-amount/monthly")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getMonthlyTotalAmount(@QueryParam("year") Long year) {
        return merchantTotalAmountService.findMonthTotalAmount(year)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/total-amount/yearly")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getYearlyTotalAmount(@QueryParam("year") Long year) {
        return merchantTotalAmountService.findYearTotalAmount(year)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/total-amount/monthly/by-id")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getMonthlyTotalAmountById(@Valid @BeanParam MonthYearTotalAmountMerchant req) {
        return merchantTotalAmountByIdService.findMonthTotalAmountById(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/total-amount/yearly/by-id")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getYearlyTotalAmountById(@Valid @BeanParam MonthYearTotalAmountMerchant req) {
        return merchantTotalAmountByIdService.findYearTotalAmountById(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/total-amount/monthly/by-api-key")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getMonthlyTotalAmountByApiKey(@Valid @BeanParam MonthYearTotalAmountApiKey req) {
        return merchantTotalAmountByApiKeyService.findMonthTotalAmountByApiKey(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/total-amount/yearly/by-api-key")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getYearlyTotalAmountByApiKey(@Valid @BeanParam MonthYearTotalAmountApiKey req) {
        return merchantTotalAmountByApiKeyService.findYearTotalAmountByApiKey(req)
                .map(response -> Response.ok(response).build());
    }
}
