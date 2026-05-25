package com.sanedge.controller;

import com.sanedge.domain.requests.transaction.CreateTransactionRequest;
import com.sanedge.domain.requests.transaction.FindAllTransactionCardNumber;
import com.sanedge.domain.requests.transaction.FindAllTransactions;
import com.sanedge.domain.requests.transaction.UpdateTransactionRequest;
import com.sanedge.domain.requests.transaction.stats.MonthStatusTransaction;
import com.sanedge.domain.requests.transaction.stats.MonthYearPaymentMethod;
import com.sanedge.domain.requests.transaction.statsbycard.MonthStatusTransactionCardNumber;
import com.sanedge.domain.requests.transaction.statsbycard.YearStatusTransactionCardNumber;
import com.sanedge.service.transaction.TransactionCommandService;
import com.sanedge.service.transaction.TransactionQueryService;
import com.sanedge.service.transaction.stats.amount.TransactionAmountByCardService;
import com.sanedge.service.transaction.stats.amount.TransactionAmountService;
import com.sanedge.service.transaction.stats.method.TransactionMethodByCardService;
import com.sanedge.service.transaction.stats.method.TransactionMethodService;
import com.sanedge.service.transaction.stats.status.TransactionStatusByCardService;
import com.sanedge.service.transaction.stats.status.TransactionStatusService;

import io.smallrye.mutiny.Uni;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.BeanParam;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/transactions")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TransactionController {

    @Inject
    TransactionQueryService transactionQueryService;

    @Inject
    TransactionCommandService transactionCommandService;

    @Inject
    TransactionAmountService transactionAmountService;

    @Inject
    TransactionMethodService transactionMethodService;

    @Inject
    TransactionStatusService transactionStatusService;

    @Inject
    TransactionAmountByCardService transactionAmountByCardService;

    @Inject
    TransactionMethodByCardService transactionMethodByCardService;

    @Inject
    TransactionStatusByCardService transactionStatusByCardService;

    @GET
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findAll(@Valid @BeanParam FindAllTransactions req) {
        return transactionQueryService.findAll(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/by-card")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findAllByCardNumber(@Valid @BeanParam FindAllTransactionCardNumber req) {
        return transactionQueryService.findAllByCardNumber(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/active")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findActive(@Valid @BeanParam FindAllTransactions req) {
        return transactionQueryService.findByActive(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/trashed")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findTrashed(@Valid @BeanParam FindAllTransactions req) {
        return transactionQueryService.findByTrashed(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/{id}")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF", "ROLE_USER" })
    public Uni<Response> findById(@PathParam("id") Long id) {
        return transactionQueryService.findById(id)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/merchant/{merchantId}")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF", "ROLE_USER" })
    public Uni<Response> findByMerchantId(@PathParam("merchantId") Long merchantId) {
        return transactionQueryService.findByMerchantId(merchantId)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/create")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF", "ROLE_USER" })
    public Uni<Response> create(
            @HeaderParam("X-api-Key") String apiKey,
            @Valid CreateTransactionRequest req) {
        return transactionCommandService.create(apiKey, req)
                .map(response -> Response.status(Response.Status.CREATED).entity(response).build());
    }

    @POST
    @Path("/update")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF", "ROLE_USER" })
    public Uni<Response> update(
            @HeaderParam("X-api-Key") String apiKey,
            @Valid UpdateTransactionRequest req) {
        return transactionCommandService.update(apiKey, req)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/trash/{id}")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> trash(@PathParam("id") Long id) {
        return transactionCommandService.trashed(id)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/restore/{id}")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> restore(@PathParam("id") Long id) {
        return transactionCommandService.restore(id)
                .map(response -> Response.ok(response).build());
    }

    @DELETE
    @Path("/{id}")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> deletePermanent(@PathParam("id") Long id) {
        return transactionCommandService.deletePermanent(id)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/restore-all")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> restoreAll() {
        return transactionCommandService.restoreAll()
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/delete-all")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> deleteAll() {
        return transactionCommandService.deleteAll()
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/amount/monthly")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findMonthlyAmounts(@QueryParam("year") Long year) {
        return transactionAmountService.findMonthlyAmounts(year)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/amount/yearly")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findYearlyAmounts(@QueryParam("year") Long year) {
        return transactionAmountService.findYearlyAmounts(year)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/amount/monthly/by-card")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findMonthlyAmountsByCard(@Valid @BeanParam MonthYearPaymentMethod req) {
        return transactionAmountByCardService.findMonthlyAmounts(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/amount/yearly/by-card")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findYearlyAmountsByCard(@Valid @BeanParam MonthYearPaymentMethod req) {
        return transactionAmountByCardService.findYearlyAmounts(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/method/monthly")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findMonthlyMethods(@QueryParam("year") Long year) {
        return transactionMethodService.findMonthlyMethod(year)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/method/yearly")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findYearlyMethods(@QueryParam("year") Long year) {
        return transactionMethodService.findYearlyMethod(year)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/method/monthly/by-card")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findMonthlyMethodsByCard(@Valid @BeanParam MonthYearPaymentMethod req) {
        return transactionMethodByCardService.findMonthlyMethod(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/method/yearly/by-card")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findYearlyMethodsByCard(@Valid @BeanParam MonthYearPaymentMethod req) {
        return transactionMethodByCardService.findYearlyMethod(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/status/monthly/success")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findMonthlyStatusSuccess(@Valid @BeanParam MonthStatusTransaction req) {
        return transactionStatusService.findMonthStatusSuccess(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/status/yearly/success")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findYearlyStatusSuccess(@QueryParam("year") Long year) {
        return transactionStatusService.findYearlyStatusSuccess(year)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/status/monthly/failed")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findMonthlyStatusFailed(@Valid @BeanParam MonthStatusTransaction req) {
        return transactionStatusService.findMonthStatusFailed(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/status/yearly/failed")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findYearlyStatusFailed(@QueryParam("year") Long year) {
        return transactionStatusService.findYearlyStatusFailed(year)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/status/monthly/success/by-card")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findMonthlyStatusSuccessByCard(@Valid @BeanParam MonthStatusTransactionCardNumber req) {
        return transactionStatusByCardService.findMonthStatusSuccess(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/status/yearly/success/by-card")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findYearlyStatusSuccessByCard(@Valid @BeanParam YearStatusTransactionCardNumber req) {
        return transactionStatusByCardService.findYearlyStatusSuccess(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/status/monthly/failed/by-card")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findMonthlyStatusFailedByCard(@Valid @BeanParam MonthStatusTransactionCardNumber req) {
        return transactionStatusByCardService.findMonthStatusFailed(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/status/yearly/failed/by-card")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findYearlyStatusFailedByCard(@Valid @BeanParam YearStatusTransactionCardNumber req) {
        return transactionStatusByCardService.findYearlyStatusFailed(req)
                .map(response -> Response.ok(response).build());
    }
}
