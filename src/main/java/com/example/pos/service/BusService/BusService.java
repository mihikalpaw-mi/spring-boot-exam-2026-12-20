package com.example.pos.service.BusService;

import com.example.pos.dto.Bus.BusRequest;
import com.example.pos.dto.Bus.BusResponse;
import com.example.pos.network.ResponseData;
import com.example.pos.service.BusRoute.BusRouteServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class BusService implements IBusService{

private final BusServiceImpl busServiceImpl;

    public BusService(BusRouteServiceImpl busRouteServiceImpl, BusServiceImpl busServiceImpl) {
        this.busServiceImpl = busServiceImpl;

    }

    @Override
    public ResponseData<BusResponse> createBus(BusRequest request) {
        try {
            return busServiceImpl.createBus( request) ;
        } catch (Exception exception) {
            return ResponseData.error(
                    HttpStatus.INTERNAL_SERVER_ERROR,"Unable To Create Bus"
            );
        }
    }
}
