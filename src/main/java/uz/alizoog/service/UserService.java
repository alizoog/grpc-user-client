package uz.alizoog.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import user.UserResponse;
import uz.alizoog.model.User;
import uz.alizoog.service.grpc.GrpcUserService;

@Service
@RequiredArgsConstructor
public class UserService {

    private final GrpcUserService grpcService;

    public User getUser(Long id) {
        UserResponse response = grpcService.getUser(id);
        return toEntity(response);
    }

    private User toEntity(UserResponse response) {
        User user = new User();
        user.setId(response.getId());
        user.setFirstName(response.getFirstName());
        user.setLastName(response.getLastName());
        user.setEmail(response.getEmail());
        user.setAge(response.getAge());
        return user;
    }
}
