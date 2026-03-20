package com.freightlink.service;

import com.freightlink.dto.reports.ReportResponseDto;
import com.freightlink.entity.type.PreferredMode;
import com.freightlink.repository.BookingRepository;
import com.freightlink.repository.ShipmentRepository;
import org.springframework.stereotype.Service;

@Service
public class ReportsServiceImpl implements ReportsService{

    private final ShipmentRepository shipmentRepository;
    private final BookingRepository bookingRepository;

    public ReportsServiceImpl(ShipmentRepository shipmentRepository, BookingRepository bookingRepository) {
        this.shipmentRepository = shipmentRepository;
        this.bookingRepository = bookingRepository;
    }

    @Override
    public ReportResponseDto generateReports() {
        ReportResponseDto reportsRes = new ReportResponseDto();

        reportsRes.setTotalShipment(shipmentRepository.count());
        reportsRes.setRoad(shipmentRepository.countByBooking_mode(PreferredMode.ROAD));
        reportsRes.setRail(shipmentRepository.countByBooking_mode(PreferredMode.RAIL));
        reportsRes.setSea(shipmentRepository.countByBooking_mode(PreferredMode.SEA));

        reportsRes.setRevenue(shipmentRepository.sumPrice());
        reportsRes.setCost(shipmentRepository.sumDistance() * 2);
        reportsRes.setProfit(shipmentRepository.sumPrice() - (shipmentRepository.sumDistance() * 2));

        return reportsRes;
    }
}
