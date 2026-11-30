package com.recoia.recommendation_service.client;

import com.recoia.interaction_service.grpc.*;

import com.recoia.recommendation_service.dto.interaction.InteractionDTO;
import com.recoia.recommendation_service.dto.interaction.FeedbackDTO;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

import jakarta.annotation.PreDestroy;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class InteractionClient {

    private final ManagedChannel channel;

    private final InteractionGrpcServiceGrpc.InteractionGrpcServiceBlockingStub grpcClient;

    public InteractionClient() {

        this.channel = ManagedChannelBuilder
                .forAddress("localhost", 9091)
                .usePlaintext()
                .build();

        this.grpcClient = InteractionGrpcServiceGrpc
                .newBlockingStub(channel);
    }

    public List<InteractionDTO> getStudentInteractions(Long studentId) {

        StudentRequest request = StudentRequest.newBuilder()
                .setStudentId(studentId)
                .build();

        InteractionList response =
                grpcClient.getStudentInteractions(request);

        return response.getInteractionsList()
                .stream()
                .map(interaction -> {
                    InteractionDTO dto = new InteractionDTO();
                    dto.setId(interaction.getId());
                    dto.setStudentId(interaction.getStudentId());
                    dto.setFormationId(interaction.getFormationId());
                    dto.setType(interaction.getType());
                    dto.setRating(interaction.getRating());
                    return dto;
                })
                .toList();
    }

    public List<FeedbackDTO> getStudentFeedbacks(Long studentId) {

        StudentRequest request = StudentRequest.newBuilder()
                .setStudentId(studentId)
                .build();

        FeedbackList response =
                grpcClient.getStudentFeedbacks(request);

        return response.getFeedbacksList()
                .stream()
                .map(feedback -> {
                    FeedbackDTO dto = new FeedbackDTO();
                    dto.setId(feedback.getId());
                    dto.setStudentId(feedback.getStudentId());
                    dto.setFormationId(feedback.getFormationId());
                    dto.setDecision(feedback.getDecision());
                    dto.setComment(feedback.getComment());
                    return dto;
                })
                .toList();
    }

    @PreDestroy
    public void shutdown() {
        channel.shutdown();
    }
}