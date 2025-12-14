package com.example.PruebaSubocol.infrastructure.adapter.messaging;

import com.example.PruebaSubocol.application.service.MessagePublisher;
import com.example.PruebaSubocol.domain.model.Order;
import com.example.PruebaSubocol.infrastructure.exception.ApiException;
import com.example.PruebaSubocol.infrastructure.exception.ErrorCode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.sqs.SqsClient;
import software.amazon.awssdk.services.sqs.model.SendMessageRequest;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class SqsMessagePublisher implements MessagePublisher {
    private final SqsClient sqsClient;
    private final ObjectMapper objectMapper;

    @Value("${aws.sqs.queueUrl}")
    private String queueUrl;

    @Override
    public void publishOrderCreated(Order order) {
        try {
            if (order == null || order.getId() == null) {
                throw new ApiException(ErrorCode.INVALID_ORDER_AMOUNT,
                        "Invalid order data");
            }

            Map<String, Object> message = buildMessage(order);
            String messageBody = objectMapper.writeValueAsString(message);

            SendMessageRequest messageRequest = SendMessageRequest.builder()
                    .queueUrl(queueUrl)
                    .messageBody(messageBody)
                    .build();

            sqsClient.sendMessage(messageRequest);
            log.info("Order {} published to SQS", order.getId());
        } catch (ApiException e) {
            throw e;
        } catch (Exception e) {
            log.error("Failed to publish order {}", order.getId(), e);
            throw new ApiException(ErrorCode.SQS_PUBLISH_FAILED,
                    "Queue URL: " + queueUrl + ", Error: " + e.getMessage());
        }
    }

    private Map<String, Object> buildMessage(Order order) {
        Map<String, Object> message = new HashMap<>();
        message.put("orderId", order.getId());
        message.put("productName", order.getProductName());
        message.put("quantity", order.getQuantity());
        message.put("totalAmount", order.getTotalAmount());
        message.put("status", order.getStatus().name());
        message.put("userId", order.getUserId());
        message.put("updatedAt", order.getUpdatedAt());
        return message;
    }
}
