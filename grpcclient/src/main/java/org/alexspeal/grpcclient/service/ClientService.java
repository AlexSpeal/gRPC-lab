package org.alexspeal.grpcclient.service;

import net.devh.boot.grpc.client.inject.GrpcClient;
import org.alexspeal.grpcserver.FibProto;
import org.alexspeal.grpcserver.MathServiceGrpc;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientService {

    @GrpcClient("MyGrpcService")
    private MathServiceGrpc.MathServiceBlockingStub blockingStub;

    public List<Long> getFibonacci(Integer n) {
        FibProto.FibRequest req = FibProto.FibRequest
                .newBuilder()
                .setN(n)
                .build();

        FibProto.FibReply reply = blockingStub.getFibonacci(req);
        return reply.getSequenceList();
    }
}
