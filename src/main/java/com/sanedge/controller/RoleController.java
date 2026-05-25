package com.sanedge.controller;

import com.sanedge.domain.requests.role.CreateRoleRequest;
import com.sanedge.domain.requests.role.FindAllRoles;
import com.sanedge.domain.requests.role.UpdateRoleRequest;
import com.sanedge.service.role.RoleQueryService;
import com.sanedge.service.role.RoleCommandService;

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

@Path("/roles")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RoleController {

    @Inject
    RoleQueryService roleQueryService;

    @Inject
    RoleCommandService roleCommandService;

    @GET
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<Response> findAllPaginated(@BeanParam FindAllRoles request) {
        return roleQueryService.findAllPaginated(request)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/active")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<Response> findActivePaginated(@BeanParam FindAllRoles request) {
        return roleQueryService.findActivePaginated(request)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/trashed")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<Response> findTrashedPaginated(@BeanParam FindAllRoles request) {
        return roleQueryService.findTrashedPaginated(request)
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/{id}")
    @RolesAllowed({ "ROLE_ADMIN", "ROLE_MODERATOR" })
    public Uni<Response> findById(@PathParam("id") Long id) {
        return roleQueryService.findById(id)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/create")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> createRole(@Valid CreateRoleRequest request) {
        return roleCommandService.create(request)
                .map(response -> Response.status(Response.Status.CREATED).entity(response).build());
    }

    @POST
    @Path("/update/{id}")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> updateRole(@PathParam("id") Long id, @Valid UpdateRoleRequest request) {
        request.setRoleId(id.intValue());

        return roleCommandService.update(request)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/trash/{id}")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> trashRole(@PathParam("id") Long id) {
        return roleCommandService.trash(id)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/restore/{id}")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> restoreRole(@PathParam("id") Long id) {
        return roleCommandService.restore(id)
                .map(response -> Response.ok(response).build());
    }

    @DELETE
    @Path("/permanent/{id}")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> deletePermanent(@PathParam("id") Long id) {
        return roleCommandService.deletePermanent(id)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/restore-all")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> restoreAllTrashed() {
        return roleCommandService.restoreAllTrashedRoles()
                .map(response -> Response.ok(response).build());
    }

    @DELETE
    @Path("/delete-all-trashed")
    @RolesAllowed("ROLE_ADMIN")
    public Uni<Response> deleteAllTrashed() {
        return roleCommandService.deleteAllTrashedRoles()
                .map(response -> Response.ok(response).build());
    }
}