package com.upskill;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@RestController
public class AdvancedSSEController {

    private List<SseEmitter> emitters = new CopyOnWriteArrayList<>();

    @GetMapping(value = "/stream-over-sse-connection", produces = "text/event-stream")
    public SseEmitter openSseConnection() {
        var emitter = new SseEmitter(60_000L);
        emitters.add(emitter);
        emitter.onCompletion(() -> emitters.remove(emitter));
        emitter.onTimeout(() -> emitters.remove(emitter));
        emitter.onError((e) -> emitters.remove(emitter));
        return emitter;
    }



    /// This function is called when an external event occurs, and it sends the event to all connected clients via SSE.
    /// e.g. when rider moves with your order, this function gets called and it sends the event to all connected clients via SSE.
    public void onExternalEvent(String event){
        for (var emitter : emitters) {
            try {
                emitter.send(event);
            } catch (Exception e) {
                emitter.completeWithError(e);
            }
        }
    }
}
