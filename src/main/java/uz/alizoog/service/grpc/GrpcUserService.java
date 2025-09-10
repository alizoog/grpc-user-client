package uz.alizoog.service.grpc;


import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.springframework.stereotype.Service;
import user.UserRequest;
import user.UserResponse;
import user.UserServiceGrpc;

@Service
public class GrpcUserService extends UserServiceGrpc.UserServiceImplBase {

    public UserResponse getUser(Long id) {

        UserRequest request = UserRequest.newBuilder().setId(id).build();

        ManagedChannel channel = ManagedChannelBuilder
                .forAddress("localhost", 786)
                .usePlaintext()
                .build();


        UserServiceGrpc.UserServiceBlockingStub stub = UserServiceGrpc.newBlockingStub(channel);

        UserResponse response = stub.getUser(request);

        channel.shutdown();

        return response;
    }
}
