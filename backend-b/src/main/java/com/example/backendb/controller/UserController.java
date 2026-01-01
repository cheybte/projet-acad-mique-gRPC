package com.example.backendb.controller;

import com.example.backendb.grpc.GrpcUserClient;
import com.example.grpc.UserProto;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final GrpcUserClient grpcUserClient;

    public UserController(GrpcUserClient grpcUserClient) {
        this.grpcUserClient = grpcUserClient;
    }

    @GetMapping
    public Object listUsers() {
        UserProto.UsersList list = grpcUserClient.listUsers();
        return list.getUsersList().stream()
                .map(u -> Map.of(
                        "id", u.getId(),
                        "name", u.getName(),
                        "email", u.getEmail(),
                        "found", u.getFound()
                ))
                .toList();
    }

    @GetMapping("/{id}")
    public Object getUser(@PathVariable long id) {
        UserProto.UserResponse resp = grpcUserClient.getUserById(id);
        if (!resp.getFound()) return Map.of("found", false);
        return Map.of(
                "id", resp.getId(),
                "name", resp.getName(),
                "email", resp.getEmail(),
                "found", true
        );
    }
}
