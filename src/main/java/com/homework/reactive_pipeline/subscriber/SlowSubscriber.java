package com.homework.reactive_pipeline.subscriber;

import com.homework.reactive_pipeline.model.SensorEvent;
import org.reactivestreams.Subscription;
import reactor.core.publisher.BaseSubscriber;

public class SlowSubscriber extends BaseSubscriber<SensorEvent> {

    private int processedCount = 0;

    @Override
    protected void hookOnSubscribe(Subscription subscription) {
        System.out.println("Subscriber: onSubscribe triggered. Requesting first 5 items...");
        request(5);
    }

    @Override
    protected void hookOnNext(SensorEvent value) {
        processedCount++;
        System.out.println("Subscriber: onNext received event ID " + value.getEventId() + " | Temp: " + value.getTemperature());

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        if (processedCount % 5 == 0) {
            System.out.println("Subscriber: Batch of 5 processed. Requesting 5 more...");
            request(5);
        }
    }

    @Override
    protected void hookOnComplete() {
        System.out.println("Subscriber: onComplete triggered. Stream ended.");
    }

    @Override
    protected void hookOnError(Throwable throwable) {
        System.err.println("Subscriber: onError triggered. Error: " + throwable.getMessage());
    }
}