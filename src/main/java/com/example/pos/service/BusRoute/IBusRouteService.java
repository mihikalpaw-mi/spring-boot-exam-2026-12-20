package com.example.pos.service.BusRoute;

import com.example.pos.dto.BusRoute.BusRouteRequest;
import com.example.pos.dto.BusRoute.RouteResponse;
import com.example.pos.network.ResponseData;
import org.springframework.stereotype.Service;

@Service
public interface IBusRouteService {

    ResponseData<RouteResponse> createBusRoute(BusRouteRequest request);
}
