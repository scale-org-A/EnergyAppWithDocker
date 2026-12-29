package ro.tuc.listeners;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TestListener {

    @RabbitListener(queues = "sync_queue_devices")
    public void receiveTest(String message) {
        System.out.println(">>> RECEIVED FROM RABBIT: " + message);
    }
}
