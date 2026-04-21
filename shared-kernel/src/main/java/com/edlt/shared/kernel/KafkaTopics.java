package com.edlt.shared.kernel;

public final class KafkaTopics {

    public static final String RAW_EVENTS = "learning.events.raw";
    public static final String PROCESSED_EVENTS = "learning.events.processed";
    public static final String NOTIFICATION_TRIGGERS = "learning.notifications.triggered";
    public static final String DEAD_LETTER_EVENTS = "learning.events.dlt";

    private KafkaTopics() {
    }
}

