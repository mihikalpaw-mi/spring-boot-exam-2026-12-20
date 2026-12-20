package com.example.pos.controller.BusController;

import com.example.pos.dto.Bus.BusRequest;
import com.example.pos.dto.Bus.BusResponse;
import com.example.pos.network.ApiResponseWrapper;
import com.example.pos.network.NetworkUtils;
import com.example.pos.service.BusService.IBusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BusController implements IBusController{

    @Autowired
    private IBusService busService;
    @Override
    public ResponseEntity<ApiResponseWrapper<BusResponse>> createBus(BusRequest request) {
        return NetworkUtils.wrap(busService.createBus(request));
    }
}
