package com.freightlink.controller;

import com.freightlink.dto.invoice.InvoiceReponseDto;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;

import java.awt.image.RescaleOp;
import java.util.List;

public interface InvoiceController {

    public ResponseEntity<Page<InvoiceReponseDto>> getAllInvoices(int page, int size);

//    public List<InvoiceReponseDto> getAllPendingInvoices();
//
//    public List<InvoiceReponseDto> getAllCompletedInvoices();
//
    public ResponseEntity<List<InvoiceReponseDto>> getAllInvoicesOfCustomer(String customerId);
//
    public ResponseEntity<Void> updatePaymentStatus(String invoiceId);
}
