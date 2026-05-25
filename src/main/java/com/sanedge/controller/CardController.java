package com.sanedge.controller;

import com.sanedge.domain.requests.card.CreateCardRequest;
import com.sanedge.domain.requests.card.FindAllCards;
import com.sanedge.domain.requests.card.MonthYearCardNumberCard;
import com.sanedge.domain.requests.card.UpdateCardRequest;
import com.sanedge.service.card.CardCommandService;
import com.sanedge.service.card.CardDashboardService;
import com.sanedge.service.card.CardQueryService;
import com.sanedge.service.card.stats.CardBalanceService;
import com.sanedge.service.card.stats.CardTopupAmountService;
import com.sanedge.service.card.stats.CardTransactionAmountService;
import com.sanedge.service.card.stats.CardTransferAmountService;
import com.sanedge.service.card.stats.CardWithdrawAmountService;
import com.sanedge.service.card.statsbycard.CardBalanceByCardService;
import com.sanedge.service.card.statsbycard.CardTopupAmountByCardService;
import com.sanedge.service.card.statsbycard.CardTransactionAmountByCardService;
import com.sanedge.service.card.statsbycard.CardTransferAmountByCardService;
import com.sanedge.service.card.statsbycard.CardWithdrawAmountByCardService;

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

@Path("/api/cards")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CardController {

        @Inject
        CardQueryService cardQueryService;

        @Inject
        CardCommandService cardCommandService;

        @Inject
        CardBalanceService cardBalanceService;

        @Inject
        CardTopupAmountService cardTopupAmountService;

        @Inject
        CardTransactionAmountService cardTransactionAmountService;

        @Inject
        CardTransferAmountService cardTransferAmountService;

        @Inject
        CardWithdrawAmountService cardWithdrawAmountService;

        @Inject
        CardDashboardService cardDashboardService;

        @Inject
        CardBalanceByCardService cardBalanceByCardService;

        @Inject
        CardTopupAmountByCardService cardTopupAmountByCardService;

        @Inject
        CardTransactionAmountByCardService cardTransactionAmountByCardService;

        @Inject
        CardTransferAmountByCardService cardTransferAmountByCardService;

        @Inject
        CardWithdrawAmountByCardService cardWithdrawAmountByCardService;

        @GET
        @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
        public Uni<Response> findCards(@Valid @BeanParam FindAllCards req) {
                return cardQueryService.findAll(req)
                                .map(response -> Response.ok(response).build());
        }

        @GET
        @Path("/active")
        @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
        public Uni<Response> findActiveCards(@Valid @BeanParam FindAllCards req) {
                return cardQueryService.findByActive(req)
                                .map(response -> Response.ok(response).build());
        }

        @GET
        @Path("/trashed")
        @RolesAllowed("ROLE_ADMIN")
        public Uni<Response> findTrashedCards(@Valid @BeanParam FindAllCards req) {
                return cardQueryService.findByTrashed(req)
                                .map(response -> Response.ok(response).build());
        }

        @GET
        @Path("/{id}")
        @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
        public Uni<Response> findCard(@PathParam("id") Long id) {
                return cardQueryService.findById(id)
                                .map(response -> Response.ok(response).build());
        }

        @GET
        @Path("/by-user/{user_id}")
        @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
        public Uni<Response> findCardByUser(@PathParam("user_id") Long userId) {
                return cardQueryService.findByUserId(userId)
                                .map(response -> Response.ok(response).build());
        }

        @GET
        @Path("/by-number/{card_number}")
        @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
        public Uni<Response> findCardByNumber(@PathParam("card_number") String cardNumber) {
                return cardQueryService.findByCardNumber(cardNumber)
                                .map(response -> Response.ok(response).build());
        }

        @POST
        @Path("/create")
        @RolesAllowed("ROLE_ADMIN")
        public Uni<Response> createCard(@Valid CreateCardRequest request) {
                return cardCommandService.createCard(request)
                                .map(response -> Response.status(Response.Status.CREATED).entity(response).build());
        }

        @POST
        @Path("/update")
        @RolesAllowed("ROLE_ADMIN")
        public Uni<Response> updateCard(@Valid UpdateCardRequest request) {
                return cardCommandService.updateCard(request)
                                .map(response -> Response.ok(response).build());
        }

        @POST
        @Path("/trash/{id}")
        @RolesAllowed("ROLE_ADMIN")
        public Uni<Response> trashCard(@PathParam("id") Long id) {
                return cardCommandService.trashCard(id)
                                .map(response -> Response.ok(response).build());
        }

        @POST
        @Path("/restore/{id}")
        @RolesAllowed("ROLE_ADMIN")
        public Uni<Response> restoreCard(@PathParam("id") Long id) {
                return cardCommandService.restoreCard(id)
                                .map(response -> Response.ok(response).build());
        }

        @DELETE
        @Path("/{id}")
        @RolesAllowed("ROLE_ADMIN")
        public Uni<Response> deleteCard(@PathParam("id") Long id) {
                return cardCommandService.deleteCard(id)
                                .map(response -> Response.ok(response).build());
        }

        @POST
        @Path("/restore-all")
        @RolesAllowed("ROLE_ADMIN")
        public Uni<Response> restoreAllCards() {
                return cardCommandService.restoreAll()
                                .map(response -> Response.ok(response).build());
        }

        @POST
        @Path("/delete-all")
        @RolesAllowed("ROLE_ADMIN")
        public Uni<Response> deleteAllCards() {
                return cardCommandService.deleteAll()
                                .map(response -> Response.ok(response).build());
        }

        @GET
        @Path("/stats/balance/monthly")
        @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
        public Uni<Response> findMonthlyBalance(@QueryParam("year") Long year) {
                return cardBalanceService.findMonthBalance(year)
                                .map(response -> Response.ok(response).build());
        }

        @GET
        @Path("/stats/balance/yearly")
        @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
        public Uni<Response> findYearlyBalance(@QueryParam("year") Long year) {
                return cardBalanceService.findYearBalance(year)
                                .map(response -> Response.ok(response).build());
        }

        @GET
        @Path("/stats/topup/monthly")
        @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
        public Uni<Response> findMonthlyTopupAmount(@QueryParam("year") Long year) {
                return cardTopupAmountService.findMonthAmount(year)
                                .map(response -> Response.ok(response).build());
        }

        @GET
        @Path("/stats/topup/yearly")
        @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
        public Uni<Response> findYearlyTopupAmount(@QueryParam("year") Long year) {
                return cardTopupAmountService.findYearAmount(year)
                                .map(response -> Response.ok(response).build());
        }

        @GET
        @Path("/stats/transaction/monthly")
        @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
        public Uni<Response> findMonthlyTransactionAmount(@QueryParam("year") Long year) {
                return cardTransactionAmountService.findMonthAmount(year)
                                .map(response -> Response.ok(response).build());
        }

        @GET
        @Path("/stats/transaction/yearly")
        @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
        public Uni<Response> findYearlyTransactionAmount(@QueryParam("year") Long year) {
                return cardTransactionAmountService.findYearAmount(year)
                                .map(response -> Response.ok(response).build());
        }

        @GET
        @Path("/stats/transfer/monthly/sender")
        @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
        public Uni<Response> findMonthlyTransferAmountSender(@QueryParam("year") Long year) {
                return cardTransferAmountService.findMonthAmountSender(year)
                                .map(response -> Response.ok(response).build());
        }

        @GET
        @Path("/stats/transfer/monthly/receiver")
        @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
        public Uni<Response> findMonthlyTransferAmountReceiver(@QueryParam("year") Long year) {
                return cardTransferAmountService.findMonthAmountReceiver(year)
                                .map(response -> Response.ok(response).build());
        }

        @GET
        @Path("/stats/transfer/yearly/sender")
        @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
        public Uni<Response> findYearlyTransferAmountSender(@QueryParam("year") Long year) {
                return cardTransferAmountService.findYearAmountSender(year)
                                .map(response -> Response.ok(response).build());
        }

        @GET
        @Path("/stats/transfer/yearly/receiver")
        @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
        public Uni<Response> findYearlyTransferAmountReceiver(@QueryParam("year") Long year) {
                return cardTransferAmountService.findYearAmountReceiver(year)
                                .map(response -> Response.ok(response).build());
        }

        @GET
        @Path("/stats/withdraw/monthly")
        @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
        public Uni<Response> findMonthlyWithdrawAmount(@QueryParam("year") Long year) {
                return cardWithdrawAmountService.findMonthAmount(year)
                                .map(response -> Response.ok(response).build());
        }

        @GET
        @Path("/stats/withdraw/yearly")
        @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
        public Uni<Response> findYearlyWithdrawAmount(@QueryParam("year") Long year) {
                return cardWithdrawAmountService.findYearAmount(year)
                                .map(response -> Response.ok(response).build());
        }

        @GET
        @Path("/stats/balance/monthly/by-card")
        @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF", "ROLE_USER" })
        public Uni<Response> getMonthlyBalanceByCard(
                        @QueryParam("year") Long year,
                        @QueryParam("cardNumber") String cardNumber) {
                MonthYearCardNumberCard req = new MonthYearCardNumberCard(cardNumber, year);
                return cardBalanceByCardService.findMonthBalanceByCard(req)
                                .map(response -> Response.ok(response).build());
        }

        @GET
        @Path("/stats/balance/yearly/by-card")
        @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF", "ROLE_USER" })
        public Uni<Response> getYearlyBalanceByCard(
                        @QueryParam("year") Long year,
                        @QueryParam("cardNumber") String cardNumber) {
                MonthYearCardNumberCard req = new MonthYearCardNumberCard(cardNumber, year);
                return cardBalanceByCardService.findYearBalanceByCard(req)
                                .map(response -> Response.ok(response).build());
        }

        @GET
        @Path("/stats/topup/monthly/by-card")
        @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF", "ROLE_USER" })
        public Uni<Response> getMonthlyTopupAmountByCard(
                        @QueryParam("year") Long year,
                        @QueryParam("cardNumber") String cardNumber) {
                MonthYearCardNumberCard req = new MonthYearCardNumberCard(cardNumber, year);
                return cardTopupAmountByCardService.findMonthAmountByCard(req)
                                .map(response -> Response.ok(response).build());
        }

        @GET
        @Path("/stats/topup/yearly/by-card")
        @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF", "ROLE_USER" })
        public Uni<Response> getYearlyTopupAmountByCard(
                        @QueryParam("year") Long year,
                        @QueryParam("cardNumber") String cardNumber) {
                MonthYearCardNumberCard req = new MonthYearCardNumberCard(cardNumber, year);
                return cardTopupAmountByCardService.findYearAmountByCard(req)
                                .map(response -> Response.ok(response).build());
        }

        @GET
        @Path("/stats/transaction/monthly/by-card")
        @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF", "ROLE_USER" })
        public Uni<Response> getMonthlyTransactionAmountByCard(
                        @QueryParam("year") Long year,
                        @QueryParam("cardNumber") String cardNumber) {
                MonthYearCardNumberCard req = new MonthYearCardNumberCard(cardNumber, year);
                return cardTransactionAmountByCardService.findMonthAmountByCard(req)
                                .map(response -> Response.ok(response).build());
        }

        @GET
        @Path("/stats/transaction/yearly/by-card")
        @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF", "ROLE_USER" })
        public Uni<Response> getYearlyTransactionAmountByCard(
                        @QueryParam("year") Long year,
                        @QueryParam("cardNumber") String cardNumber) {
                MonthYearCardNumberCard req = new MonthYearCardNumberCard(cardNumber, year);
                return cardTransactionAmountByCardService.findYearAmountByCard(req)
                                .map(response -> Response.ok(response).build());
        }

        @GET
        @Path("/stats/transfer/monthly/by-card/sender")
        @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF", "ROLE_USER" })
        public Uni<Response> getMonthlyTransferAmountByCardSender(
                        @QueryParam("year") Long year,
                        @QueryParam("month") Integer month,
                        @QueryParam("cardNumber") String cardNumber) {
                MonthYearCardNumberCard req = new MonthYearCardNumberCard(cardNumber, year);
                return cardTransferAmountByCardService.findMonthAmountSender(req)
                                .map(response -> Response.ok(response).build());
        }

        @GET
        @Path("/stats/transfer/monthly/by-card/receiver")
        @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF", "ROLE_USER" })
        public Uni<Response> getMonthlyTransferAmountByCardReceiver(
                        @QueryParam("year") Long year,
                        @QueryParam("month") Integer month,
                        @QueryParam("cardNumber") String cardNumber) {
                MonthYearCardNumberCard req = new MonthYearCardNumberCard(cardNumber, year);
                return cardTransferAmountByCardService.findMonthAmountReceiver(req)
                                .map(response -> Response.ok(response).build());
        }

        @GET
        @Path("/stats/transfer/yearly/by-card/sender")
        @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF", "ROLE_USER" })
        public Uni<Response> getYearlyTransferAmountByCardSender(
                        @QueryParam("year") Long year,
                        @QueryParam("cardNumber") String cardNumber) {
                MonthYearCardNumberCard req = new MonthYearCardNumberCard(cardNumber, year);
                return cardTransferAmountByCardService.findYearAmountSender(req)
                                .map(response -> Response.ok(response).build());
        }

        @GET
        @Path("/stats/transfer/yearly/by-card/receiver")
        @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF", "ROLE_USER" })
        public Uni<Response> getYearlyTransferAmountByCardReceiver(
                        @QueryParam("year") Long year,
                        @QueryParam("cardNumber") String cardNumber) {
                MonthYearCardNumberCard req = new MonthYearCardNumberCard(cardNumber, year);
                return cardTransferAmountByCardService.findYearAmountReceiver(req)
                                .map(response -> Response.ok(response).build());
        }

        @GET
        @Path("/stats/withdraw/monthly/by-card")
        @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF", "ROLE_USER" })
        public Uni<Response> getMonthlyWithdrawAmountByCard(
                        @QueryParam("year") Long year,
                        @QueryParam("cardNumber") String cardNumber) {
                MonthYearCardNumberCard req = new MonthYearCardNumberCard(cardNumber, year);
                return cardWithdrawAmountByCardService.findMonthAmountByCard(req)
                                .map(response -> Response.ok(response).build());
        }

        @GET
        @Path("/stats/withdraw/yearly/by-card")
        @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF", "ROLE_USER" })
        public Uni<Response> getYearlyWithdrawAmountByCard(
                        @QueryParam("year") Long year,
                        @QueryParam("cardNumber") String cardNumber) {
                MonthYearCardNumberCard req = new MonthYearCardNumberCard(cardNumber, year);
                return cardWithdrawAmountByCardService.findYearAmountByCard(req)
                                .map(response -> Response.ok(response).build());
        }

        @GET
        @Path("/dashboard")
        @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF" })
        public Uni<Response> findCardDashboard() {
                return cardDashboardService.dashboard()
                                .map(response -> Response.ok(response).build());
        }

        @GET
        @Path("/dashboard/{card_number}")
        @RolesAllowed({ "ROLE_ADMIN", "ROLE_STAFF", "ROLE_USER" })
        public Uni<Response> findCardDashboardByCardNumber(@PathParam("card_number") String cardNumber) {
                return cardDashboardService.dashboardByCard(cardNumber)
                                .map(response -> Response.ok(response).build());
        }
}
