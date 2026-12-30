package com.upskill;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
public class SimpleSSEController {

    @GetMapping(value = "/stream-live-data", produces = "text/event-stream")
    public SseEmitter sseConnection(){
        var emitter = new SseEmitter(60_000L);

        //simulating the live data stream just for demo purpose.
        // in real world this data will come from some external source like database or message queue.
        // check @AdvancedSSEController.java for real world example.
        new Thread(() -> {
            try {
                for (int i = 0; i < 10; i++) {
                    emitter.send("Message " + i);
                    Thread.sleep(1000);
                }
                emitter.complete();
            } catch (Exception e) {
                emitter.completeWithError(e);
            }
        }).start();

        return emitter;
    }
}
