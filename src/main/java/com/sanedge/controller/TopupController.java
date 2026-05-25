package com.sanedge.controller;

import com.sanedge.domain.requests.topup.CreateTopupRequest;
import com.sanedge.domain.requests.topup.FindAllTopups;
import com.sanedge.domain.requests.topup.FindAllTopupsByCardNumber;
import com.sanedge.domain.requests.topup.UpdateTopupRequest;
import com.sanedge.domain.requests.topup.stats.MonthTopupStatus;
import com.sanedge.domain.requests.topup.stats.YearMonthMethod;
import com.sanedge.domain.requests.topup.statsbycard.MonthTopupStatusCardNumber;
import com.sanedge.domain.requests.topup.statsbycard.YearTopupStatusCardNumber;
import com.sanedge.service.topup.TopupCommandService;
import com.sanedge.service.topup.TopupQueryService;
import com.sanedge.service.topup.stats.amount.TopupAmountByCardService;
import com.sanedge.service.topup.stats.amount.TopupAmountService;
import com.sanedge.service.topup.stats.method.TopupMethodByCardService;
import com.sanedge.service.topup.stats.method.TopupMethodService;
import com.sanedge.service.topup.stats.status.TopupStatusByCardService;
import com.sanedge.service.topup.stats.status.TopupStatusService;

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

@Path("/api/topups")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TopupController {

    @Inject
    TopupQueryService topupQueryService;

    @Inject
    TopupCommandService topupCommandService;

    @Inject
    TopupAmountService topupAmountService;

    @Inject
    TopupMethodService topupMethodService;

    @Inject
    TopupStatusService topupStatusService;

    @Inject
    TopupAmountByCardService topupAmountByCardService;

    @Inject
    TopupMethodByCardService topupMethodByCardService;

    @Inject
    TopupStatusByCardService topupStatusByCardService;

    @GET
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findAll(@Valid @BeanParam FindAllTopups req) {
        return topupQueryService.findAll(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/by-card")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findAllByCardNumber(@Valid @BeanParam FindAllTopupsByCardNumber req) {
        return topupQueryService.findAllByCardNumber(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/active")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findActive(@Valid @BeanParam FindAllTopups req) {
        return topupQueryService.findActive(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/trashed")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findTrashed(@Valid @BeanParam FindAllTopups req) {
        return topupQueryService.findTrashed(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/{id}")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF", "ROLE_USER" })
    public Uni<Response> findById(@PathParam("id") Long id) {
        return topupQueryService.findById(id)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/card/{cardNumber}")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF", "ROLE_USER" })
    public Uni<Response> findByCard(@PathParam("cardNumber") String cardNumber) {
        return topupQueryService.findByCard(cardNumber)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/create")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF", "ROLE_USER" })
    public Uni<Response> create(@Valid CreateTopupRequest req) {
        return topupCommandService.create(req)
                .map(response -> Response.status(Response.Status.CREATED).entity(response).build());
    }

    @POST
    @Path("/update")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF", "ROLE_USER" })
    public Uni<Response> update(@Valid UpdateTopupRequest req) {
        return topupCommandService.update(req)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/trash/{id}")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> trash(@PathParam("id") Long id) {
        return topupCommandService.trashed(id)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/restore/{id}")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> restore(@PathParam("id") Long id) {
        return topupCommandService.restore(id)
                .map(response -> Response.ok(response).build());
    }

    @DELETE
    @Path("/{id}")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> deletePermanent(@PathParam("id") Long id) {
        return topupCommandService.deletePermanent(id)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/restore-all")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> restoreAll() {
        return topupCommandService.restoreAll()
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/delete-all")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> deleteAll() {
        return topupCommandService.deleteAll()
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/amount/monthly")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getMonthlyAmounts(@QueryParam("year") Long year) {
        return topupAmountService.findMonthlyAmounts(year)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/amount/yearly")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getYearlyAmounts(@QueryParam("year") Long year) {
        return topupAmountService.findYearlyAmounts(year)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/amount/monthly/by-card")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getMonthlyAmountsByCard(@Valid @BeanParam YearMonthMethod req) {
        return topupAmountByCardService.findMonthlyAmounts(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/amount/yearly/by-card")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getYearlyAmountsByCard(@Valid @BeanParam YearMonthMethod req) {
        return topupAmountByCardService.findYearlyAmounts(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/method/monthly")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getMonthlyMethods(@QueryParam("year") Long year) {
        return topupMethodService.findMonthlyMethods(year)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/method/yearly")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getYearlyMethods(@QueryParam("year") Long year) {
        return topupMethodService.findYearlyMethods(year)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/method/monthly/by-card")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getMonthlyMethodsByCard(@Valid @BeanParam YearMonthMethod req) {
        return topupMethodByCardService.findMonthlyMethods(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/method/yearly/by-card")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getYearlyMethodsByCard(@Valid @BeanParam YearMonthMethod req) {
        return topupMethodByCardService.findYearlyMethods(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/status/monthly/success")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getMonthlyStatusSuccess(@Valid @BeanParam MonthTopupStatus req) {
        return topupStatusService.findMonthStatusSuccess(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/status/yearly/success")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getYearlyStatusSuccess(@QueryParam("year") Long year) {
        return topupStatusService.findYearlyStatusSuccess(year)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/status/monthly/failed")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getMonthlyStatusFailed(@Valid @BeanParam MonthTopupStatus req) {
        return topupStatusService.findMonthStatusFailed(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/status/yearly/failed")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getYearlyStatusFailed(@QueryParam("year") Long year) {
        return topupStatusService.findYearlyStatusFailed(year)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/status/monthly/success/by-card")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getMonthlyStatusSuccessByCard(@Valid @BeanParam MonthTopupStatusCardNumber req) {
        return topupStatusByCardService.findMonthStatusSuccess(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/status/yearly/success/by-card")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getYearlyStatusSuccessByCard(@Valid @BeanParam YearTopupStatusCardNumber req) {
        return topupStatusByCardService.findYearlyStatusSuccess(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/status/monthly/failed/by-card")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getMonthlyStatusFailedByCard(@Valid @BeanParam MonthTopupStatusCardNumber req) {
        return topupStatusByCardService.findMonthStatusFailed(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/status/yearly/failed/by-card")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getYearlyStatusFailedByCard(@Valid @BeanParam YearTopupStatusCardNumber req) {
        return topupStatusByCardService.findYearlyStatusFailed(req)
                .map(response -> Response.ok(response).build());
    }
}
