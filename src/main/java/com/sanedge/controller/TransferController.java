package com.sanedge.controller;

import com.sanedge.domain.requests.transfers.CreateTransferRequest;
import com.sanedge.domain.requests.transfers.FindAllTransfers;
import com.sanedge.domain.requests.transfers.UpdateTransferRequest;
import com.sanedge.domain.requests.transfers.stats.MonthStatusTransfer;
import com.sanedge.domain.requests.transfers.statsbycard.MonthStatusTransferCardNumber;
import com.sanedge.domain.requests.transfers.statsbycard.MonthYearCardNumber;
import com.sanedge.domain.requests.transfers.statsbycard.YearStatusTransferCardNumber;
import com.sanedge.service.transfer.TransferCommandService;
import com.sanedge.service.transfer.TransferQueryService;
import com.sanedge.service.transfer.stats.amount.TransferAmountByCardService;
import com.sanedge.service.transfer.stats.amount.TransferAmountService;
import com.sanedge.service.transfer.stats.status.TransferStatusByCardService;
import com.sanedge.service.transfer.stats.status.TransferStatusService;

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

@Path("/api/transfers")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TransferController {

    @Inject
    TransferQueryService transferQueryService;

    @Inject
    TransferCommandService transferCommandService;

    @Inject
    TransferAmountService transferAmountService;

    @Inject
    TransferStatusService transferStatusService;

    @Inject
    TransferAmountByCardService transferAmountByCardService;

    @Inject
    TransferStatusByCardService transferStatusByCardService;

    @GET
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findAll(@Valid @BeanParam FindAllTransfers req) {
        return transferQueryService.findAll(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/{id}")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findById(@PathParam("id") Long id) {
        return transferQueryService.findById(id)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/active")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findActive(@Valid @BeanParam FindAllTransfers req) {
        return transferQueryService.findByActive(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/trashed")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findTrashed(@Valid @BeanParam FindAllTransfers req) {
        return transferQueryService.findByTrashed(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/from/{transferFrom}")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF", "ROLE_USER" })
    public Uni<Response> findByTransferFrom(@PathParam("transferFrom") String transferFrom) {
        return transferQueryService.findByTransferFrom(transferFrom)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/to/{transferTo}")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF", "ROLE_USER" })
    public Uni<Response> findByTransferTo(@PathParam("transferTo") String transferTo) {
        return transferQueryService.findByTransferTo(transferTo)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/create")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF", "ROLE_USER" })
    public Uni<Response> create(@Valid CreateTransferRequest req) {
        return transferCommandService.create(req)
                .map(response -> Response.status(Response.Status.CREATED).entity(response).build());
    }

    @POST
    @Path("/update")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> update(@Valid UpdateTransferRequest req) {
        return transferCommandService.update(req)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/trash/{id}")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> trash(@PathParam("id") Long id) {
        return transferCommandService.trashed(id)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/restore/{id}")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> restore(@PathParam("id") Long id) {
        return transferCommandService.restore(id)
                .map(response -> Response.ok(response).build());
    }

    @DELETE
    @Path("/{id}")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> deletePermanent(@PathParam("id") Long id) {
        return transferCommandService.deletePermanent(id)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/restore-all")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> restoreAll() {
        return transferCommandService.restoreAll()
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/delete-all")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> deleteAll() {
        return transferCommandService.deleteAll()
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/amount/monthly")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findMonthlyAmounts(@QueryParam("year") Long year) {
        return transferAmountService.findMonthlyAmounts(year)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/amount/yearly")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findYearlyAmounts(@QueryParam("year") Long year) {
        return transferAmountService.findYearlyAmounts(year)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/amount/monthly/by-card/sender")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findMonthlyAmountsBySender(@Valid @BeanParam MonthYearCardNumber req) {
        return transferAmountByCardService.findMonthlyAmountsBySender(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/amount/monthly/by-card/receiver")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findMonthlyAmountsByReceiver(@Valid @BeanParam MonthYearCardNumber req) {
        return transferAmountByCardService.findMonthlyAmountsByReceiver(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/amount/yearly/by-card/sender")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findYearlyAmountsBySender(@Valid @BeanParam MonthYearCardNumber req) {
        return transferAmountByCardService.findYearlyAmountsBySender(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/amount/yearly/by-card/receiver")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findYearlyAmountsByReceiver(@Valid @BeanParam MonthYearCardNumber req) {
        return transferAmountByCardService.findYearlyAmountsByReceiver(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/status/monthly/success")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findMonthlyStatusSuccess(@Valid @BeanParam MonthStatusTransfer req) {
        return transferStatusService.findMonthStatusSuccess(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/status/yearly/success")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findYearlyStatusSuccess(@QueryParam("year") Long year) {
        return transferStatusService.findYearlyStatusSuccess(year)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/status/monthly/failed")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findMonthlyStatusFailed(@Valid @BeanParam MonthStatusTransfer req) {
        return transferStatusService.findMonthStatusFailed(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/status/yearly/failed")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findYearlyStatusFailed(@QueryParam("year") Long year) {
        return transferStatusService.findYearlyStatusFailed(year)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/status/monthly/success/by-card")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findMonthlyStatusSuccessByCard(@Valid @BeanParam MonthStatusTransferCardNumber req) {
        return transferStatusByCardService.findMonthStatusSuccessByCard(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/status/yearly/success/by-card")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findYearlyStatusSuccessByCard(@Valid @BeanParam YearStatusTransferCardNumber req) {
        return transferStatusByCardService.findYearlyStatusSuccessByCard(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/status/monthly/failed/by-card")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findMonthlyStatusFailedByCard(@Valid @BeanParam MonthStatusTransferCardNumber req) {
        return transferStatusByCardService.findMonthStatusFailedByCard(req)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/stats/status/yearly/failed/by-card")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
    public Uni<Response> findYearlyStatusFailedByCard(@Valid @BeanParam YearStatusTransferCardNumber req) {
        return transferStatusByCardService.findYearlyStatusFailedByCard(req)
                .map(response -> Response.ok(response).build());
    }
}
