package com.example.testcloudgateway;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.HandlerFunction;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;

import java.net.URI;

import static org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions.route;

@Configuration
class RouteConfiguration {

    @Bean
    public RouterFunction<ServerResponse> redirectToNewHost() {
        return route("redirect_route").GET(redirect()).build();
    }


    public static HandlerFunction<ServerResponse> redirect() {
        return request -> {
            String uri = request.requestPath().subPath(1).value();
            return ServerResponse.temporaryRedirect(URI.create(uri)).build();
        };
    }
}
