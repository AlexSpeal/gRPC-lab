package org.alexspeal.grpcserver.service;

import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import org.alexspeal.grpcserver.FibProto;
import org.alexspeal.grpcserver.MathServiceGrpc;

import java.util.ArrayList;
import java.util.List;

@GrpcService
public class MathServiceImpl extends MathServiceGrpc.MathServiceImplBase {

    @Override
    public void getFibonacci(FibProto.FibRequest request, StreamObserver<FibProto.FibReply> responseObserver) {
        int n = request.getN();
        List<Long> seq = fibonacci(n);

        FibProto.FibReply reply = FibProto.FibReply.newBuilder()
                .addAllSequence(seq)
                .build();

        responseObserver.onNext(reply);
        responseObserver.onCompleted();
    }

    private List<Long> fibonacci(int n) {
        List<Long> res = new ArrayList<>();
        if (n <= 0) return res;
        long a = 0, b = 1;
        res.add(a);
        if (n == 1) return res;
        res.add(b);
        for (int i = 3; i <= n; i++) {
            long c = a + b;
            res.add(c);
            a = b;
            b = c;
        }
        return res;
    }
}
