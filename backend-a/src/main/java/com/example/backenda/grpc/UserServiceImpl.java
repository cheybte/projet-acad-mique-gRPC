package com.example.backenda.grpc;

import com.example.backenda.repository.UserRepository;
import com.example.grpc.UserProto;
import com.example.grpc.UserServiceGrpc;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class UserServiceImpl extends UserServiceGrpc.UserServiceImplBase {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void listUsers(UserProto.ListUsersRequest request,
                          StreamObserver<UserProto.UsersList> responseObserver) {

        var listB = UserProto.UsersList.newBuilder();

        userRepository.findAll().forEach(u -> {
            listB.addUsers(UserProto.UserResponse.newBuilder()
                    .setId(u.getId())
                    .setName(u.getName())
                    .setEmail(u.getEmail())
                    .setFound(true)
                    .build());
        });

        responseObserver.onNext(listB.build());
        responseObserver.onCompleted();
    }

    @Override
    public void getUser(UserProto.UserRequest request,
                        StreamObserver<UserProto.UserResponse> responseObserver) {

        long id = request.getId();

        var resp = userRepository.findById(id)
                .map(u -> UserProto.UserResponse.newBuilder()
                        .setId(u.getId())
                        .setName(u.getName())
                        .setEmail(u.getEmail())
                        .setFound(true)
                        .build())
                .orElse(UserProto.UserResponse.newBuilder()
                        .setFound(false)
                        .build());

        responseObserver.onNext(resp);
        responseObserver.onCompleted();
    }
}
