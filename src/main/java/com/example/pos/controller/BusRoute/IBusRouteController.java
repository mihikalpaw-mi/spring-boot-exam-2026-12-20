package com.example.pos.controller.BusRoute;


import com.example.pos.constant.EndpointConstants;
import com.example.pos.dto.BusRoute.BusRouteRequest;
import com.example.pos.dto.BusRoute.RouteResponse;
import com.example.pos.network.ApiResponseWrapper;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(EndpointConstants.V1 + EndpointConstants.BUS_ROUTES)
public interface IBusRouteController {

    @PostMapping
    ResponseEntity<ApiResponseWrapper<RouteResponse>> createBusRoute(@Valid @RequestBody BusRouteRequest request) ;
}
