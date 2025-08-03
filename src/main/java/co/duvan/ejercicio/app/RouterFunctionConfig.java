package co.duvan.ejercicio.app;

import co.duvan.ejercicio.app.handler.UserHandler;
import co.duvan.ejercicio.app.model.UserDocument;
import co.duvan.ejercicio.app.services.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RouterFunctions.route;
import static org.springframework.web.reactive.function.server.RequestPredicates.*;

@Configuration
public class RouterFunctionConfig {

    @Bean
    public RouterFunction<ServerResponse> routes(UserHandler handler) {

        return route(GET("/api/v2"), handler::list)
                .andRoute(GET("/api/v2/{id}"), handler::ver)
                .andRoute(POST("/api/v2"), handler::create)
                .andRoute(PUT("/api/v2/{id}"), handler::editar)
                .andRoute(DELETE("/api/v2/{id}"), handler::eliminar);

    }

}
