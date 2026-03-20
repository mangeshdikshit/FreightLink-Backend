package com.freightlink.controller;

import com.freightlink.dto.invoice.InvoiceReponseDto;
import com.freightlink.service.InvoiceService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class InvoiceControllerImpl implements InvoiceController{

    private final InvoiceService invoiceService;

    public InvoiceControllerImpl(InvoiceService invoiceService) {
        this.invoiceService = invoiceService;
    }

    @Override
    @GetMapping("/admin/invoices")
    public ResponseEntity<Page<InvoiceReponseDto>> getAllInvoices(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size) {
        return ResponseEntity.ok(invoiceService.getAllInvoices(page, size));
    }

    @Override
    @GetMapping("customer/invoices/{customerId}")
    public ResponseEntity<List<InvoiceReponseDto>> getAllInvoicesOfCustomer(@PathVariable String customerId) {
        return ResponseEntity.ok(invoiceService.getAllInvoicesOfCustomer(customerId));
    }

    @Override
    @PutMapping("customer/invoices/{invoiceId}")
    public ResponseEntity<Void> updatePaymentStatus(@PathVariable String invoiceId) {
        invoiceService.updatePaymentStatus(invoiceId);
        return ResponseEntity.ok().build();
    }
}
