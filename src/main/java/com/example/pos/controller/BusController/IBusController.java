package com.example.pos.controller.BusController;


import com.example.pos.constant.EndpointConstants;
import com.example.pos.dto.Bus.BusRequest;
import com.example.pos.dto.Bus.BusResponse;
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
@RequestMapping(EndpointConstants.V1 + EndpointConstants.BUSES)
public interface IBusController {

    @PostMapping
    ResponseEntity<ApiResponseWrapper<BusResponse>> createBus(@Valid @RequestBody BusRequest request) ;
}
