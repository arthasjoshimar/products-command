package com.jesus.course.springcloud.kafka.command.handlers;

import com.jesus.course.springcloud.kafka.command.models.Command;
import com.jesus.course.springcloud.kafka.command.models.dto.ProductDto;
import org.slf4j.Logger;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;

@Configuration
public class ProductCommandConsumer {
    private static final Logger LOGGER = org.slf4j.LoggerFactory.getLogger(ProductCommandConsumer.class);

    @Bean
    public Consumer<Command<ProductDto>> handlerCommands() {
        return command -> {
            LOGGER.info("Received command: type={}, body={}", command.type(), command.body());
        };
    }
}
