package ro.tuc.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
@RequiredArgsConstructor
public class RabbitTestController {

    private final RabbitTemplate rabbitTemplate;

    @GetMapping("/send")
    public String sendTestMessage() {
        String msg = "Hello from User Microservice!";

        rabbitTemplate.convertAndSend(
                "sync_exchange",
                "user.test",
                msg
        );

        return "Message sent: " + msg;
    }
}
