package org.example.grpcserver.service.impl;

import com.example.grpccommon.CommonMessageResponse;
import com.example.grpccommon.GetMessageByIdRequest;
import com.example.grpccommon.GetMessagesAfterDateRequest;
import com.example.grpccommon.RpcMessageServiceGrpc;
import com.google.protobuf.StringValue;
import com.google.protobuf.Timestamp;
import com.google.protobuf.UInt32Value;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import net.devh.boot.grpc.server.service.GrpcService;
import org.example.grpcserver.domain.entity.Message;
import org.example.grpcserver.service.MessageService;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;

@GrpcService
@RequiredArgsConstructor
public class GrpcMessageServiceImpl extends RpcMessageServiceGrpc.RpcMessageServiceImplBase {
    private final MessageService messageService;

    @Override
    public void getMessageById(GetMessageByIdRequest request, StreamObserver<CommonMessageResponse> responseObserver) {
        Message message = messageService.getById(request.getId().getValue());
        CommonMessageResponse response = getCommonMessageResponse(message);
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void getMessagesAfterDate(GetMessagesAfterDateRequest request, StreamObserver<CommonMessageResponse> responseObserver) {
        LocalDateTime date = LocalDateTime.ofEpochSecond(request.getDate().getSeconds(), request.getDate().getNanos(), ZoneOffset.UTC);
        List<Message> messages = messageService.getMessagesAfterDate(date);
        for (Message message : messages) {
            CommonMessageResponse response = getCommonMessageResponse(message);
            responseObserver.onNext(response);
        }
        responseObserver.onCompleted();
    }

    private CommonMessageResponse getCommonMessageResponse(Message message) {
        return CommonMessageResponse.newBuilder()
                .setId(UInt32Value.of(message.getId()))
                .setText(StringValue.of(message.getText()))
                .setCreatedAt(Timestamp.newBuilder()
                        .setSeconds(message.getCreatedAt().getSecond())
                        .setNanos(message.getCreatedAt().getNano())
                )
                .build();
    }
}
