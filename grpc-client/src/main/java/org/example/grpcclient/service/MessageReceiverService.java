package org.example.grpcclient.service;

import com.example.grpccommon.CommonMessageResponse;
import com.example.grpccommon.GetMessageByIdRequest;
import com.example.grpccommon.GetMessagesAfterDateRequest;
import com.example.grpccommon.RpcMessageServiceGrpc;
import com.google.protobuf.Timestamp;
import com.google.protobuf.UInt32Value;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class MessageReceiverService {

    @GrpcClient("message-blocking-client")
    private RpcMessageServiceGrpc.RpcMessageServiceBlockingStub messageServiceBlockingStub;

    @GrpcClient("message-async-client")
    private RpcMessageServiceGrpc.RpcMessageServiceStub messageServiceAsyncStub;

    public void receiveMessageById(Integer id) {
        GetMessageByIdRequest request = GetMessageByIdRequest.newBuilder()
                .setId(UInt32Value.of(id))
                .build();
        CommonMessageResponse response = messageServiceBlockingStub.getMessageById(request);
        System.out.println(response);
    }

    public void receiveMessageAfterDate(LocalDateTime date) {
        GetMessagesAfterDateRequest request = GetMessagesAfterDateRequest.newBuilder()
                        .setDate(Timestamp.newBuilder()
                                .setSeconds(date.getSecond())
                                .setNanos(date.getNano())
                        ).build();
        StreamObserver<CommonMessageResponse> responseObserver = new StreamObserver<CommonMessageResponse>() {

            @Override
            public void onNext(CommonMessageResponse commonMessageResponse) {
                System.out.println(commonMessageResponse);
            }

            @Override
            public void onError(Throwable throwable) {

            }

            @Override
            public void onCompleted() {

            }
        };
        messageServiceAsyncStub.getMessagesAfterDate(request, responseObserver);
    }
}
