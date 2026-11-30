package com.recoia.interaction_service.grpc;

import com.recoia.interaction_service.entity.Interaction;
import com.recoia.interaction_service.grpc.FeedbackList;
import com.recoia.interaction_service.grpc.FeedbackMessage;
import com.recoia.interaction_service.grpc.InteractionGrpcServiceGrpc;
import com.recoia.interaction_service.grpc.InteractionList;
import com.recoia.interaction_service.grpc.InteractionMessage;
import com.recoia.interaction_service.grpc.StudentRequest;
import com.recoia.interaction_service.entity.Feedback;
import com.recoia.interaction_service.repository.InteractionRepository;
import com.recoia.interaction_service.repository.FeedbackRepository;

import io.grpc.Server;
import io.grpc.ServerBuilder;
import io.grpc.stub.StreamObserver;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@Component
public class InteractionGrpcServer {

    private Server server;

    private final InteractionRepository interactionRepository;
    private final FeedbackRepository feedbackRepository;

    public InteractionGrpcServer(
            InteractionRepository interactionRepository,
            FeedbackRepository feedbackRepository) {

        this.interactionRepository = interactionRepository;
        this.feedbackRepository = feedbackRepository;
    }

    @PostConstruct
    public void start() throws IOException {

        server = ServerBuilder.forPort(9091)
                .addService(new InteractionGrpcServiceImpl(
                        interactionRepository,
                        feedbackRepository))
                .build()
                .start();

        System.out.println("Serveur gRPC démarré sur le port 9091");
    }

    @PreDestroy
    public void stop() {

        if (server != null) {
            server.shutdown();
            System.out.println("Serveur gRPC arrêté");
        }
    }

    static class InteractionGrpcServiceImpl
            extends InteractionGrpcServiceGrpc.InteractionGrpcServiceImplBase {

        private final InteractionRepository interactionRepository;
        private final FeedbackRepository feedbackRepository;

        InteractionGrpcServiceImpl(
                InteractionRepository interactionRepository,
                FeedbackRepository feedbackRepository) {

            this.interactionRepository = interactionRepository;
            this.feedbackRepository = feedbackRepository;
        }

        @Override
        public void getStudentInteractions(
                StudentRequest request,
                StreamObserver<InteractionList> responseObserver) {

            List<Interaction> interactions =
                    interactionRepository.findByStudentId(request.getStudentId());

            System.out.println(
                "gRPC : récupération des interactions de l'étudiant "
                + request.getStudentId()
            );

            InteractionList.Builder response = InteractionList.newBuilder();

            for (Interaction interaction : interactions) {

                InteractionMessage message = InteractionMessage.newBuilder()
                        .setId(interaction.getId())
                        .setStudentId(interaction.getStudentId())
                        .setFormationId(interaction.getFormationId())
                        .setType(interaction.getType())
                        .setRating(interaction.getRating() == null ? 0 : interaction.getRating())
                        .setCreatedAt(formatDate(interaction.getCreatedAt()))
                        .build();

                response.addInteractions(message);
            }

            responseObserver.onNext(response.build());
            responseObserver.onCompleted();
        }

        @Override
        public void getStudentFeedbacks(
                StudentRequest request,
                StreamObserver<FeedbackList> responseObserver) {

            List<Feedback> feedbacks =
                    feedbackRepository.findByStudentId(request.getStudentId());

            System.out.println(
                "gRPC : récupération des feedbacks de l'étudiant "
                + request.getStudentId()
            );
            
            FeedbackList.Builder response = FeedbackList.newBuilder();

            for (Feedback feedback : feedbacks) {

                FeedbackMessage message = FeedbackMessage.newBuilder()
                        .setId(feedback.getId())
                        .setStudentId(feedback.getStudentId())
                        .setFormationId(feedback.getFormationId())
                        .setDecision(feedback.getDecision())
                        .setComment(feedback.getComment() == null ? "" : feedback.getComment())
                        .setCreatedAt(formatDate(feedback.getCreatedAt()))
                        .build();

                response.addFeedbacks(message);
            }

            responseObserver.onNext(response.build());
            responseObserver.onCompleted();
        }

        private String formatDate(LocalDateTime date) {
            return date == null ? "" : date.toString();
        }
    }
}
