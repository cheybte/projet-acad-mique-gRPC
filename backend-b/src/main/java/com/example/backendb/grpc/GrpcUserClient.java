package com.example.backendb.grpc;

import com.example.grpc.UserProto;
import com.example.grpc.UserServiceGrpc;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Component;

@Component
public class GrpcUserClient {

    @GrpcClient("userservice")
    private UserServiceGrpc.UserServiceBlockingStub userStub;

    public UserProto.UserResponse getUserById(long id) {
        UserProto.UserRequest req = UserProto.UserRequest.newBuilder().setId(id).build();
        return userStub.getUser(req);
    }

    public UserProto.UsersList listUsers() {
        return userStub.listUsers(UserProto.ListUsersRequest.newBuilder().build());
    }
}
