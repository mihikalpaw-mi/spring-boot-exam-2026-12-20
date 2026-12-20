package com.example.pos.service.BusRoute;

import com.example.pos.dto.BusRoute.BusRouteRequest;
import com.example.pos.dto.BusRoute.RouteResponse;
import com.example.pos.entity.BusRoute;
import com.example.pos.network.ResponseData;
import com.example.pos.repository.BusRoute.IBusRouteRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class BusRouteServiceImpl {

    public final IBusRouteRepository busRouteRepository;

    public BusRouteServiceImpl(IBusRouteRepository busRouteRepository) {
        this.busRouteRepository = busRouteRepository;
    }

    public ResponseData<RouteResponse> createBusRoute(BusRouteRequest request) {

        if (!request.getActive()) {
            return ResponseData.error(
                    HttpStatus.BAD_REQUEST , "Route should be Active"
            );
        }

        if (request.getOrigin().equals(request.getDestination())) {
            return ResponseData.error(
                    HttpStatus.BAD_REQUEST , "Origin And Destination Should Be Differ"
            );
        }

        BusRoute busRoute = new BusRoute();

        busRoute.setRouteCode(request.getRouteCode());
        busRoute.setOrigin(request.getOrigin());
        busRoute.setDestination(request.getDestination());
        busRoute.setFarePerSeat(request.getFarePerSeat());
        busRoute.setActive(request.getActive());

        BusRoute savedBusRoute = busRouteRepository.save(busRoute) ;

        RouteResponse routeResponse = new RouteResponse(
                savedBusRoute.getRouteId(),
                savedBusRoute.getRouteCode().toUpperCase(),
                savedBusRoute.getOrigin(),
                savedBusRoute.getDestination(),
                savedBusRoute.getFarePerSeat(),
                savedBusRoute.isActive()
        );

        return ResponseData.created(
                routeResponse, "created successfully"
        );


    }


}
