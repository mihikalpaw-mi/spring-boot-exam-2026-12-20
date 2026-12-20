package com.example.pos.service.BusService;

import com.example.pos.dto.Bus.BusRequest;
import com.example.pos.dto.Bus.BusResponse;
import com.example.pos.entity.Bus;
import com.example.pos.entity.BusRoute;
import com.example.pos.entity.SeatCapacity;
import com.example.pos.network.ResponseData;
import com.example.pos.repository.Bus.IBusRepository;
import com.example.pos.repository.BusRoute.IBusRouteRepository;
import com.example.pos.repository.SeatCapacity.ISeatCapacityRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class BusServiceImpl {

    private final IBusRepository busRepository;
    private final IBusRouteRepository busRouteRepository;

    private final ISeatCapacityRepository seatCapacityRepository;

    public BusServiceImpl(IBusRepository busRepository, IBusRouteRepository busRouteRepository, ISeatCapacityRepository seatCapacityRepository) {
        this.busRepository = busRepository;
        this.busRouteRepository = busRouteRepository;
        this.seatCapacityRepository = seatCapacityRepository;
    }

    public ResponseData<BusResponse> createBus(BusRequest request) {

        BusRoute busRoute = busRouteRepository.findById(request.getRouteId()).orElse(null);
        SeatCapacity seatCapacity = seatCapacityRepository.findById(request.getCapacityId()).orElse(null) ;

        if (busRoute == null) {
            return ResponseData.error(
                    HttpStatus.BAD_REQUEST, "Route Does Not Exist"
            );
        }

        if (!busRoute.isActive()) {
            return ResponseData.error(
                    HttpStatus.BAD_REQUEST, "Route should be Active"
            );
        }



        Bus bus = new Bus();

        bus.setRegistrationNumber(request.getRegistrationNumber());
        bus.setDepartureTime(LocalTime.parse(request.getDepartureTime()));
        bus.setRoute(busRoute);
        bus.setCapacity(seatCapacity);
        bus.setActive(request.getActive());

        Bus savedBus = busRepository.save(bus);

        List<Integer> seats = new ArrayList<>();


        BusResponse busResponse = new BusResponse(
                savedBus.getBusId(),
                savedBus.getRegistrationNumber(),
                savedBus.getRoute().getRouteId(),
                savedBus.getRoute().getRouteCode(),
                savedBus.getDepartureTime(),
                savedBus.isActive(),
                savedBus.getCapacity().getId(),
                savedBus.getCapacity().getCapacityName(),
                savedBus.getCapacity().getTotalSeats()


        );

        return ResponseData.created(
                busResponse,"Bus Created Successfully"
        );


    }
}
