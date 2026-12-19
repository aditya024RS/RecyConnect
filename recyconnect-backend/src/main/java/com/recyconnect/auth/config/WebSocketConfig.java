package com.recyconnect.auth.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

import java.util.Arrays;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Value("${app.frontend-urls}")
    private String frontendUrls;

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        String[] allowedOrigins = Arrays.stream(frontendUrls.split(","))
            .map(String::trim)
            .filter(origin -> !origin.isEmpty())
            .toArray(String[]::new);

        // This is the endpoint the frontend will connect to for the WebSocket handshake.
        registry.addEndpoint("/ws")
            .setAllowedOrigins(allowedOrigins)
                .withSockJS();
    }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        // These are the prefixes for messages sent from the client to the server.
        registry.setApplicationDestinationPrefixes("/app");

        // These are the prefixes for messages sent from the server to the client.
        // A '/queue' is typically used for one-to-one messaging.
        registry.enableSimpleBroker("/queue");
    }
}