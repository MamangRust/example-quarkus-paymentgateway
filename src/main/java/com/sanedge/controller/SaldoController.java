package com.sanedge.controller;

import com.sanedge.domain.requests.saldo.CreateSaldoRequest;
import com.sanedge.domain.requests.saldo.FindAllSaldos;
import com.sanedge.domain.requests.saldo.MonthTotalSaldoBalance;
import com.sanedge.domain.requests.saldo.UpdateSaldoRequest;
import com.sanedge.service.saldo.SaldoCommandService;
import com.sanedge.service.saldo.SaldoQueryService;
import com.sanedge.service.saldo.stats.SaldoBalanceService;
import com.sanedge.service.saldo.stats.SaldoTotalAmountService;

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

@Path("/api/saldos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SaldoController {

    @Inject
    SaldoQueryService saldoQueryService;

    @Inject
    SaldoCommandService saldoCommandService;

    @Inject
    SaldoBalanceService saldoBalanceService;

    @Inject
    SaldoTotalAmountService saldoTotalAmountService;

    @GET
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findAll(@Valid @BeanParam FindAllSaldos req) {
        return saldoQueryService.findAll(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/active")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findActive(@Valid @BeanParam FindAllSaldos req) {
        return saldoQueryService.findActive(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/trashed")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findTrashed(@Valid @BeanParam FindAllSaldos req) {
        return saldoQueryService.findTrashed(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/{id}")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findById(@PathParam("id") Long id) {
        return saldoQueryService.findById(id)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/by-card/{cardNumber}")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findByCard(@PathParam("cardNumber") String cardNumber) {
        return saldoQueryService.findByCard(cardNumber)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/create")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> create(@Valid CreateSaldoRequest req) {
        return saldoCommandService.create(req)
                .map(response -> Response.status(Response.Status.CREATED).entity(response).build());
    }

    @POST
    @Path("/update")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> update(@Valid UpdateSaldoRequest req) {
        return saldoCommandService.update(req)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/trash/{id}")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> trash(@PathParam("id") Long id) {
        return saldoCommandService.trash(id)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/restore/{id}")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> restore(@PathParam("id") Long id) {
        return saldoCommandService.restore(id)
                .map(response -> Response.ok(response).build());
    }

    @DELETE
    @Path("/{id}")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> delete(@PathParam("id") Long id) {
        return saldoCommandService.delete(id)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/restore-all")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> restoreAll() {
        return saldoCommandService.restoreAll()
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/delete-all")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> deleteAll() {
        return saldoCommandService.deleteAll()
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/balance/monthly")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getMonthBalance(@QueryParam("year") Long year) {
        return saldoBalanceService.getMonthBalance(year)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/balance/yearly")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getYearBalance(@QueryParam("year") Long year) {
        return saldoBalanceService.getYearBalance(year)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/total-amount/monthly")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getMonthTotalBalance(@Valid @BeanParam MonthTotalSaldoBalance req) {
        return saldoTotalAmountService.findMonthTotalBalance(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/total-amount/yearly")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> getYearTotalBalance(@QueryParam("year") Long year) {
        return saldoTotalAmountService.findYearTotalBalance(year)
                .map(response -> Response.ok(response).build());
    }
}
