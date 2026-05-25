package com.sanedge.controller;

import com.sanedge.domain.requests.auth.RegisterRequest;
import com.sanedge.domain.requests.user.FindAllUsers;
import com.sanedge.domain.requests.user.UpdateUserRequest;
import com.sanedge.service.user.UserQueryService;
import com.sanedge.service.user.UserCommandService;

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
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UserController {

    @Inject
    UserQueryService userQueryService;

    @Inject
    UserCommandService userCommandService;

    @GET
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<Response> findAllPaginated(@BeanParam FindAllUsers request) {
        return userQueryService.findAllPaginated(request)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/active")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<Response> findActivePaginated(@BeanParam FindAllUsers request) {
        return userQueryService.findActivePaginated(request)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/trashed")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<Response> findTrashedPaginated(@BeanParam FindAllUsers request) {
        return userQueryService.findTrashedPaginated(request)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/{id}")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<Response> findById(@PathParam("id") Long id) {
        return userQueryService.findById(id)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/create")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> createUser(@Valid RegisterRequest request) {
        return userCommandService.createUser(request)
                .map(response -> Response.status(Response.Status.CREATED).entity(response).build());
    }

    @POST
    @Path("/update/{id}")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> updateUser(@PathParam("id") Long id, @Valid UpdateUserRequest request) {
        request.setId(id.intValue());

        return userCommandService.updateUser(request)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/trash/{id}")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> trashUser(@PathParam("id") Long id) {
        return userCommandService.trashed(id)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/restore/{id}")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> restoreUser(@PathParam("id") Long id) {
        return userCommandService.restore(id)
                .map(response -> Response.ok(response).build());
    }

    @DELETE
    @Path("/permanent/{id}")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> deletePermanent(@PathParam("id") Long id) {
        return userCommandService.deletePermanent(id)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/restore-all")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> restoreAllTrashed() {
        return userCommandService.restoreAllTrashedUsers()
                .map(response -> Response.ok(response).build());
    }

    @DELETE
    @Path("/delete-all-trashed")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> deleteAllTrashed() {
        return userCommandService.deleteAllTrashedUsers()
                .map(response -> Response.ok(response).build());
    }
}