package com.freightlink.service;

import com.freightlink.dto.invoice.InvoiceReponseDto;
import com.freightlink.entity.Booking;
import com.freightlink.entity.Customer;
import com.freightlink.entity.Invoice;
import com.freightlink.entity.Shipment;
import com.freightlink.entity.type.PaymentStatus;
import com.freightlink.exception.BusinessException;
import com.freightlink.repository.CustomerRepository;
import com.freightlink.repository.InvoiceRepository;
import com.freightlink.repository.ShipmentRepository;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class InvoiceServiceImpl implements InvoiceService{

    private final InvoiceRepository invoiceRepository;
    private final ShipmentRepository shipmentRepository;
    private final CustomerRepository customerRepository;

    public InvoiceServiceImpl(InvoiceRepository invoiceRepository, ShipmentRepository shipmentRepository, CustomerRepository customerRepository) {
        this.invoiceRepository = invoiceRepository;
        this.shipmentRepository = shipmentRepository;
        this.customerRepository = customerRepository;
    }

    @Override
    @Transactional
    public void createInvoice(String shipmentId) {
        Shipment shipment = shipmentRepository.findByShipmentId(shipmentId);
        Booking booking = shipment.getBooking();

        Invoice invoice = new Invoice(PaymentStatus.PENDING, LocalDate.now(),booking, shipment);

        shipment.setInvoice(invoice);
        booking.setInvoice(invoice);

        invoiceRepository.save(invoice);


    }

    @Override
    public Page<InvoiceReponseDto> getAllInvoices(int page, int size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("status").descending()
        );


        Page<Invoice> invoices = invoiceRepository.findAll(pageable);


        return invoices.map(invoice -> {
            Booking booking = invoice.getBooking();
            Customer customer = booking.getCustomer();
            Shipment shipment = invoice.getShipment();


            InvoiceReponseDto temp = new InvoiceReponseDto();


            temp.setInvoiceId(invoice.getInvoiceId());
            temp.setInvoiceDate(invoice.getInvoiceDate());
            temp.setPaymentStatus(invoice.getStatus().name());
            temp.setCustomerName(customer.getName());
            temp.setEmail(customer.getEmail());
            temp.setMobile(customer.getMobile());

            temp.setBookingId(booking.getBookingId());
            temp.setOrigin(booking.getOrigin());
            temp.setDestination(booking.getDestination());
            temp.setMode(booking.getMode().name());
            temp.setWeight(booking.getWeight());
            temp.setBookingDate(booking.getDate());

            temp.setPrice(shipment.getPrice());
            temp.setTotalDistance(shipment.getTotalDistance());

            return temp;

        });





//        List<InvoiceReponseDto> invoiceRes = new ArrayList<>();
//
//        for(Invoice invoice : invoices){
//            InvoiceReponseDto temp = new InvoiceReponseDto();
//
//            temp.setInvoiceId(invoice.getInvoiceId());
//            temp.setInvoiceDate(invoice.getInvoiceDate());
//            temp.setPaymentStatus(invoice.getStatus().name());
//
//            Booking booking = invoice.getBooking();
//            Customer customer = booking.getCustomer();
//            Shipment shipment = invoice.getShipment();
//
//            temp.setCustomerName(customer.getName());
//            temp.setEmail(customer.getEmail());
//            temp.setMobile(customer.getMobile());
//
//            temp.setBookingId(booking.getBookingId());
//            temp.setOrigin(booking.getOrigin());
//            temp.setDestination(booking.getDestination());
//            temp.setMode(booking.getMode().name());
//            temp.setWeight(booking.getWeight());
//            temp.setBookingDate(booking.getDate());
//
//            temp.setPrice(shipment.getPrice());
//            temp.setTotalDistance(shipment.getTotalDistance());
//
//            invoiceRes.add(temp);
//
//        }
//
//        return invoiceRes;
    }

    @Override
    public List<InvoiceReponseDto> getAllInvoicesOfCustomer(String customerId) {


        Customer customer = customerRepository.findByCustomerId(customerId);

        if(customer == null){
            throw new BusinessException("customer not found");
        }

        List<Booking> bookings = customer.getBooking();

        List<InvoiceReponseDto> invoiceRes = new ArrayList<>();






        for(Booking booking : bookings){
            InvoiceReponseDto temp = new InvoiceReponseDto();

            temp.setCustomerName(customer.getName());
            temp.setEmail(customer.getEmail());
            temp.setMobile(customer.getMobile());

            temp.setOrigin(booking.getOrigin());
            temp.setDestination(booking.getDestination());
            temp.setMode(booking.getMode().name());
            temp.setWeight(booking.getWeight());
            temp.setBookingDate(booking.getDate());

            Shipment shipment = booking.getShipment();

            if(shipment == null){
                continue;
            }

            temp.setPrice(shipment.getPrice());
            temp.setTotalDistance(shipment.getTotalDistance());

            Invoice invoice = booking.getInvoice();

            if(invoice == null){
                continue;
            }

            temp.setInvoiceId(invoice.getInvoiceId());
            temp.setInvoiceDate(invoice.getInvoiceDate());
            temp.setPaymentStatus(invoice.getStatus().name());


            invoiceRes.add(temp);

        }

        Collections.sort(invoiceRes, Comparator.comparing(InvoiceReponseDto:: getPaymentStatus).reversed());



        return invoiceRes;
    }

    @Override
    @Transactional
    public void updatePaymentStatus(String invoiceId) {
        Invoice invoice = invoiceRepository.findByInvoiceId(invoiceId);
        invoice.setStatus(PaymentStatus.COMPLETED);

    }
}
