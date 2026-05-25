package com.sanedge.controller;

import com.sanedge.domain.requests.withdraws.CreateWithdrawRequest;
import com.sanedge.domain.requests.withdraws.FindAllWithdraws;
import com.sanedge.domain.requests.withdraws.MonthStatusWithdraw;
import com.sanedge.domain.requests.withdraws.UpdateWithdrawRequest;
import com.sanedge.domain.requests.withdraws.statsbycard.MonthStatusWithdrawCardNumber;
import com.sanedge.domain.requests.withdraws.statsbycard.YearMonthCardNumber;
import com.sanedge.domain.requests.withdraws.statsbycard.YearStatusWithdrawCardNumber;
import com.sanedge.service.withdraw.WithdrawCommandService;
import com.sanedge.service.withdraw.WithdrawQueryService;
import com.sanedge.service.withdraw.stats.amount.WithdrawAmountByCardService;
import com.sanedge.service.withdraw.stats.amount.WithdrawAmountService;
import com.sanedge.service.withdraw.stats.status.WithdrawStatusByCardService;
import com.sanedge.service.withdraw.stats.status.WithdrawStatusService;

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

@Path("/api/withdraws")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class WithdrawController {

    @Inject
    WithdrawQueryService withdrawQueryService;

    @Inject
    WithdrawCommandService withdrawCommandService;

    @Inject
    WithdrawAmountService withdrawAmountService;

    @Inject
    WithdrawStatusService withdrawStatusService;

    @Inject
    WithdrawAmountByCardService withdrawAmountByCardService;

    @Inject
    WithdrawStatusByCardService withdrawStatusByCardService;

    @GET
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findAll(@Valid @BeanParam FindAllWithdraws req) {
        return withdrawQueryService.findAll(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/{id}")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF", "ROLE_USER" })
    public Uni<Response> findById(@PathParam("id") Long id) {
        return withdrawQueryService.findById(id)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/by-card/{cardNumber}")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF", "ROLE_USER" })
    public Uni<Response> findByCard(@PathParam("cardNumber") String cardNumber) {
        return withdrawQueryService.findByCard(cardNumber)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/active")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findActive(@Valid @BeanParam FindAllWithdraws req) {
        return withdrawQueryService.findByActive(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/trashed")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findTrashed(@Valid @BeanParam FindAllWithdraws req) {
        return withdrawQueryService.findByTrashed(req)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/create")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> create(@Valid CreateWithdrawRequest req) {
        return withdrawCommandService.create(req)
                .map(response -> Response.status(Response.Status.CREATED).entity(response).build());
    }

    @POST
    @Path("/update")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> update(@Valid UpdateWithdrawRequest req) {
        return withdrawCommandService.update(req)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/trash/{id}")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> trash(@PathParam("id") Long id) {
        return withdrawCommandService.trashed(id)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/restore/{id}")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> restore(@PathParam("id") Long id) {
        return withdrawCommandService.restore(id)
                .map(response -> Response.ok(response).build());
    }

    @DELETE
    @Path("/{id}")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> deletePermanent(@PathParam("id") Long id) {
        return withdrawCommandService.deletePermanent(id)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/restore-all")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> restoreAll() {
        return withdrawCommandService.restoreAll()
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/delete-all")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> deleteAll() {
        return withdrawCommandService.deleteAll()
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/amount/monthly")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findMonthlyAmounts(@QueryParam("year") Long year) {
        return withdrawAmountService.findMonthlyWithdraws(year)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/amount/yearly")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findYearlyAmounts(@QueryParam("year") Long year) {
        return withdrawAmountService.findYearlyWithdraws(year)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/amount/monthly/by-card")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findMonthlyByCard(@Valid @BeanParam YearMonthCardNumber req) {
        return withdrawAmountByCardService.findMonthlyByCardNumber(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/amount/yearly/by-card")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findYearlyByCard(@Valid @BeanParam YearMonthCardNumber req) {
        return withdrawAmountByCardService.findYearlyByCardNumber(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/status/monthly/success")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findMonthlyStatusSuccess(@Valid @BeanParam MonthStatusWithdraw req) {
        return withdrawStatusService.findMonthStatusSuccess(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/status/yearly/success")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findYearlyStatusSuccess(@QueryParam("year") Long year) {
        return withdrawStatusService.findYearlyStatusSuccess(year)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/status/monthly/failed")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findMonthlyStatusFailed(@Valid @BeanParam MonthStatusWithdraw req) {
        return withdrawStatusService.findMonthStatusFailed(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/status/yearly/failed")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findYearlyStatusFailed(@QueryParam("year") Long year) {
        return withdrawStatusService.findYearlyStatusFailed(year)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/status/monthly/success/by-card")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findMonthlyStatusSuccessByCard(@Valid @BeanParam MonthStatusWithdrawCardNumber req) {
        return withdrawStatusByCardService.findMonthStatusSuccessByCard(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/status/yearly/success/by-card")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findYearlyStatusSuccessByCard(@Valid @BeanParam YearStatusWithdrawCardNumber req) {
        return withdrawStatusByCardService.findYearlyStatusSuccessByCard(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/status/monthly/failed/by-card")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findMonthlyStatusFailedByCard(@Valid @BeanParam MonthStatusWithdrawCardNumber req) {
        return withdrawStatusByCardService.findMonthStatusFailedByCard(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/status/yearly/failed/by-card")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findYearlyStatusFailedByCard(@Valid @BeanParam YearStatusWithdrawCardNumber req) {
        return withdrawStatusByCardService.findYearlyStatusFailedByCard(req)
                .map(response -> Response.ok(response).build());
    }
}
