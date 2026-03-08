package com.project.testAPI;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
public class KafkaSSEController {

    private final KafkaConsumerService messageService;

    public KafkaSSEController(KafkaConsumerService messageService) {
        this.messageService = messageService;
    }

    @GetMapping("/stream")
    public SseEmitter streamKafkaMessages() {
        SseEmitter emitter = new SseEmitter(Long.MAX_VALUE);
        messageService.registerEmitter(emitter);
        System.out.println("KafkaSSEController.streamKafkaMessages()"+emitter);
        return emitter;
    }
}
