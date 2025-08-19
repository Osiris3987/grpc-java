package org.example.grpcclient.service;

import com.example.grpccommon.CityScoreRequest;
import com.example.grpccommon.CityScoreResponse;
import com.example.grpccommon.CityScoreServiceGrpc;
import io.grpc.StatusRuntimeException;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;


@Service
public class ScoreCalculatorService {

    @GrpcClient("city-score")
    private CityScoreServiceGrpc.CityScoreServiceBlockingStub cityScoreStub;

    public Integer getCityScore(Integer cityCode) {
        CityScoreRequest cityScoreRequest = CityScoreRequest.newBuilder()
                .setCityCode(cityCode)
                .build();
        try {
            CityScoreResponse cityScoreResponse = cityScoreStub.calculateCityScore(cityScoreRequest);
            return cityScoreResponse.getCityScore();
        } catch (StatusRuntimeException e){
            System.out.println("got an error");
            e.printStackTrace();
            System.out.println(e.getCause());
//            Status status = StatusProto.fromThrowable(e);
//            for (Any any : status.getDetailsList()) {
//                if (!any.is(CityScoreExceptionResponse.class)) {
//                    continue;
//                }
//                try {
//                    CityScoreExceptionResponse exceptionResponse = any.unpack(CityScoreExceptionResponse.class);
//                    System.out.println("timestamp: " + exceptionResponse.getTimestamp() +
//                            ", errorCode : " + exceptionResponse.getErrorCode());
//                } catch (InvalidProtocolBufferException ex) {
//                    ex.printStackTrace();
//                }
//            }
            // System.out.println(status.getCode() + " : " + status.getDescription());
        }

        // return a default value
        return Integer.valueOf(1);
    }
}
