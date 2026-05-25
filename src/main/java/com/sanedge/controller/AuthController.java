package com.sanedge.controller;

import com.sanedge.domain.requests.auth.LoginRequest;
import com.sanedge.domain.requests.auth.RefreshTokenRequest;
import com.sanedge.domain.requests.auth.RegisterRequest;
import com.sanedge.service.AuthService;

import io.smallrye.mutiny.Uni;
import jakarta.annotation.security.PermitAll;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AuthController {
    @Inject
    AuthService authService;

    @POST
    @Path("/login")
    @PermitAll
    public Uni<Response> login(@Valid LoginRequest request) {
        return authService.authenticate(request)
                .map(response -> Response.ok(response).build());
    }

    @POST
    @Path("/register")
    @PermitAll
    public Uni<Response> register(@Valid RegisterRequest request) {
        return authService.registerUser(request)
                .map(response -> Response.status(Response.Status.CREATED).entity(response).build());
    }

    @POST
    @Path("/refresh")
    @PermitAll
    public Uni<Response> refreshToken(@Valid RefreshTokenRequest request) {
        return authService.refreshToken(request.getRefreshToken())
                .map(response -> Response.ok(response).build());
    }

    @GET
    @Path("/me")
    public Uni<Response> getCurrentUser() {
        return authService.getCurrentUser()
                .map(response -> Response.ok(response).build());
    }
}