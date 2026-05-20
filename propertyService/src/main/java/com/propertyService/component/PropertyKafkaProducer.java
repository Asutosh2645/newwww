package com.propertyService.component;

import com.propertyService.dto.PropertyEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class PropertyKafkaProducer {

    @Autowired
    private final KafkaTemplate<String, Object> kafkaTemplate;


    private static final String TOPIC = "property-topic";

    public PropertyKafkaProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishEvent(PropertyEvent event) {
        kafkaTemplate.send(TOPIC, event)
                .whenComplete((result, ex) -> {
                    if (ex != null) {
                        System.out.println("FAILED: " + ex.getMessage());
                    } else {
                        System.out.println("SUCCESS");
                    }
                });
        System.out.println("Published: " + event.getPropertyName());
    }

}
