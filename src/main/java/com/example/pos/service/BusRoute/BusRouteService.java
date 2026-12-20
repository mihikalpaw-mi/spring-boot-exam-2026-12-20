package com.example.pos.service.BusRoute;

import com.example.pos.dto.BusRoute.BusRouteRequest;
import com.example.pos.dto.BusRoute.RouteResponse;
import com.example.pos.network.ResponseData;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class BusRouteService implements IBusRouteService{

    private final BusRouteServiceImpl busRouteServiceImpl;

    public BusRouteService(BusRouteServiceImpl busRouteServiceImpl) {
        this.busRouteServiceImpl = busRouteServiceImpl;
    }

    @Override
    public ResponseData<RouteResponse> createBusRoute(BusRouteRequest request) {
        try {
            return busRouteServiceImpl.createBusRoute(request);
        } catch (Exception exception) {
            return ResponseData.error(
                    HttpStatus.INTERNAL_SERVER_ERROR, "Unable To Create Bus Route"
            );
        }
    }
}
