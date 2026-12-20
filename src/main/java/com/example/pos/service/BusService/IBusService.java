package com.example.pos.service.BusService;

import com.example.pos.dto.Bus.BusRequest;
import com.example.pos.dto.Bus.BusResponse;
import com.example.pos.network.ResponseData;
import org.springframework.stereotype.Service;

@Service
public interface IBusService {

    ResponseData<BusResponse> createBus( BusRequest request) ;
}
