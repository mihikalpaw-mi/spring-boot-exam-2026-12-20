package com.example.pos.controller.BusRoute;

import com.example.pos.dto.BusRoute.BusRouteRequest;
import com.example.pos.dto.BusRoute.RouteResponse;
import com.example.pos.network.ApiResponseWrapper;
import com.example.pos.network.NetworkUtils;
import com.example.pos.service.BusRoute.IBusRouteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class BusRouteController implements IBusRouteController{

    @Autowired
    private IBusRouteService busRouteService;
    @Override
    public ResponseEntity<ApiResponseWrapper<RouteResponse>> createBusRoute(BusRouteRequest request) {
        return NetworkUtils.wrap( busRouteService.createBusRoute(request));
    }
}
