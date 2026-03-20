package com.freightlink.service;


import com.freightlink.dto.shipment.CreateShipmentDto;
import com.freightlink.dto.shipment.ShipmentResponseDto;
import com.freightlink.entity.Booking;
import com.freightlink.entity.Carrier;
import com.freightlink.entity.Shipment;
import com.freightlink.entity.type.BookingStatus;
import com.freightlink.entity.type.CarrierStatus;
import com.freightlink.entity.type.PreferredMode;
import com.freightlink.entity.type.ShipmentStatus;
import com.freightlink.graph.CityGraph;
import com.freightlink.graph.GraphFactory;
import com.freightlink.graph.RouteResult;
import com.freightlink.repository.BookingRepository;
import com.freightlink.repository.CarrierRepository;
import com.freightlink.repository.ShipmentRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;



import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ShipmentServiceImpl implements ShipmentService{

    private final ShipmentRepository shipmentRepository;
    private final BookingRepository bookingRepository;
    private final CarrierRepository carrierRepository;
    private final GraphFactory graphFactory;
    private final InvoiceService invoiceService;

    public ShipmentServiceImpl(ShipmentRepository shipmentRepository, BookingRepository bookingRepository, CarrierRepository carrierRepository, GraphFactory graphFactory, InvoiceService invoiceService) {
        this.shipmentRepository = shipmentRepository;
        this.bookingRepository = bookingRepository;
        this.carrierRepository = carrierRepository;
        this.graphFactory = graphFactory;
        this.invoiceService = invoiceService;
    }


    @Override
    @Transactional
    public void createShipment(CreateShipmentDto shipment) {
        Carrier carrier = carrierRepository.findByCarrierId(shipment.getCarrierId());
        Booking booking = bookingRepository.findByBookingId(shipment.getBookingId());

        String mode;

        if(booking.getMode() == PreferredMode.SEA){
            mode = "SEA";
        }
        else if(booking.getMode() == PreferredMode.RAIL){
            mode = "RAIL";
        }
        else{
            mode = "ROAD";
        }


        CityGraph cityGraph = graphFactory.get(mode);

        RouteResult res = cityGraph.findRoute(booking.getOrigin(),booking.getDestination());


        Shipment shipment1 = new Shipment();
        shipment1.setBooking(booking);



            shipment1.setCarrier(carrier);
            carrier.setStatus(CarrierStatus.UNAVAILABLE);



        shipment1.setCurrentLocation(res.getPath().get(0));
        shipment1.setStatus(ShipmentStatus.IN_TRANSIT);
        shipment1.setTotalDistance(res.getTotalDistance());
        shipment1.setPrice(res.getPrice());


        String checkpoints = String.join(",",res.getPath());
        shipment1.setRoutePath(checkpoints);

        shipment1.setDate(LocalDateTime.now());
        shipment1.setEstimatedDate(LocalDate.now().plusDays(res.getEstimatedDate()));

        booking.setShipment(shipment1);
        booking.setStatus(BookingStatus.ASSIGNED);
        carrier.addShipment(shipment1);
        shipmentRepository.save(shipment1);

    }

    @Override
    public List<String> getAllCities(String mode) {
        return graphFactory.get(mode).getAllCities();
    }

    @Override
    public Page<ShipmentResponseDto> getAllShipments(int page, int size) {

        Pageable pageable =PageRequest.of(
                page,
                size,
                Sort.by("date").descending()
        );

        Page<Shipment> shipment = shipmentRepository.findAll(pageable);

        return shipment.map(ship -> {
            Booking booking = ship.getBooking();
            Carrier carrier = ship.getCarrier();

//            System.out.println(ship.getBooking());
//            System.out.println(ship.getCarrier());

            List<String> route = Arrays.asList(ship.getRoutePath().split(","));

            return new ShipmentResponseDto(
                    ship.getShipmentId(),
                    ship.getCurrentLocation(),
                    ship.getStatus().name(),
                    route,
                    ship.getTotalDistance(),
                    ship.getDate(),
                    ship.getEstimatedDate(),
                    ship.getPrice(),
                    carrier.getCarrierName(),
                    carrier.getCarrierId(),
                    booking.getOrigin(),
                    booking.getDestination(),
                    booking.getMode().name(),
                    booking.getWeight(),
                    booking.getDate()
            );
        });

//        List<ShipmentResponseDto> shipmentResponse = new ArrayList<>();
//
//        for(Shipment ship : shipment){
//            ShipmentResponseDto temp = new ShipmentResponseDto();
//
//            temp.setShipmentId(ship.getShipmentId());
//            temp.setCurrentLocation(ship.getCurrentLocation());
//            temp.setShipmentStatus(ship.getStatus().name());
////            temp.setRoutePath(ship.getRoutePath());
//
//            List<String> route = Arrays.asList(ship.getRoutePath().split(","));
//            temp.setRoutePath(route);
//
//            temp.setTotalDistance(ship.getTotalDistance());
//            temp.setEstimatedDate(ship.getEstimatedDate());
//            temp.setPrice(ship.getPrice());
//
//            Booking book = ship.getBooking();
//            Carrier carrier = ship.getCarrier();
//
//
//            temp.setCarrierId(carrier.getCarrierId());
//            temp.setCarrierName(carrier.getCarrierName());
//
//            temp.setOrigin(book.getOrigin());
//            temp.setDestination(book.getDestination());
//            temp.setMode(book.getMode().name());
//            temp.setWeight(book.getWeight());
//            temp.setBookingDate(book.getDate());
//
//            shipmentResponse.add(temp);
//
//        }
//
//        return shipmentResponse;







    }

    @Override
    public Page<ShipmentResponseDto> getAllShipmentOfCustomer(String customerId, int page, int size) {

        Pageable pageable =PageRequest.of(
                page,
                size
        );

        Page<Shipment> shipment = shipmentRepository.findByBooking_customer_customerIdOrderByDateDesc(customerId,pageable);

//        System.out.println("Total elements found: " + shipment.getTotalElements());
//        System.out.println("Current page content size: " + shipment.getContent().size());

        return shipment.map(ship -> {
            Booking booking = ship.getBooking();
            Carrier carrier = ship.getCarrier();



            List<String> route = Arrays.asList(ship.getRoutePath().split(","));

            return new ShipmentResponseDto(
                    ship.getShipmentId(),
                    ship.getCurrentLocation(),
                    ship.getStatus().name(),
                    route,
                    ship.getTotalDistance(),
                    ship.getDate(),
                    ship.getEstimatedDate(),
                    ship.getPrice(),
                    carrier.getCarrierName(),
                    carrier.getCarrierId(),
                    booking.getOrigin(),
                    booking.getDestination(),
                    booking.getMode().name(),
                    booking.getWeight(),
                    booking.getDate()
            );
        });





//        List<ShipmentResponseDto> shipmentResponse = new ArrayList<>();
//
//        for(Shipment ship : shipment){
//            ShipmentResponseDto temp = new ShipmentResponseDto();
//
//            temp.setShipmentId(ship.getShipmentId());
//            temp.setCurrentLocation(ship.getCurrentLocation());
//            temp.setShipmentStatus(ship.getStatus().name());
//
//            List<String> route = Arrays.asList(ship.getRoutePath().split(","));
//            temp.setRoutePath(route);
//
//            temp.setTotalDistance(ship.getTotalDistance());
//            temp.setEstimatedDate(ship.getEstimatedDate());
//            temp.setPrice(ship.getPrice());
//
//            Booking book = ship.getBooking();
//            Carrier carrier = ship.getCarrier();
//
//
//            temp.setCarrierId(carrier.getCarrierId());
//            temp.setCarrierName(carrier.getCarrierName());
//
//            temp.setOrigin(book.getOrigin());
//            temp.setDestination(book.getDestination());
//            temp.setMode(book.getMode().name());
//            temp.setWeight(book.getWeight());
//            temp.setBookingDate(book.getDate());
//
//            shipmentResponse.add(temp);
//
//        }

//        return shipmentResponse;
    }

    @Override
    @Transactional
    public void nextCheckPoint(String shipmentId) {
        Shipment shipment = shipmentRepository.findByShipmentId(shipmentId);

        List<String> route = Arrays.asList(shipment.getRoutePath().split(","));

        String current = shipment.getCurrentLocation();

        for(int i = 0; i< route.size();i++){

            if(route.get(i).equals(current)){

                if(i == route.size() - 1){
                    break;
                }

                if(i + 1 == route.size() - 1){
                    shipment.setStatus(ShipmentStatus.DELIVERED);
                    Carrier carrier = shipment.getCarrier();
                    invoiceService.createInvoice(shipment.getShipmentId());

                    carrier.setStatus(CarrierStatus.AVAILABLE);
                }

                shipment.setCurrentLocation(route.get(i+1));
                break;
            }
        }






    }
}
