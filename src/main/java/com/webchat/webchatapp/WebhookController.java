package com.webchat.webchatapp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class WebhookController {

    private static final Logger log = LoggerFactory.getLogger(WebhookController.class);

    private static final Map<String, String> REPLIES = Map.of(
            "hi", "Hello! 👋",
            "hello", "Hello! 👋",
            "bye", "Goodbye! 👋",
            "goodbye", "Goodbye! 👋"
    );

    @PostMapping("/webhook")
    public ResponseEntity<WebhookResponse> handleMessage(@RequestBody IncomingMessage message) {
        log.info("Incoming message from '{}': {}", message.from(), message.body());

        String reply = REPLIES.getOrDefault(
                message.body().trim().toLowerCase(),
                "Sorry, I don't understand that. Try saying Hi or Bye!"
        );

        log.info("Replying to '{}': {}", message.from(), reply);

        return ResponseEntity.ok(new WebhookResponse(message.from(), reply));
    }

    public record IncomingMessage(String from, String body) {}
    public record WebhookResponse(String to, String reply) {}
}
