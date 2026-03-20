package com.freightlink.service;

import com.freightlink.dto.invoice.InvoiceReponseDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface InvoiceService {

    public void createInvoice(String shipmentId);

    public Page<InvoiceReponseDto> getAllInvoices(int page, int size);

    public List<InvoiceReponseDto> getAllInvoicesOfCustomer(String customerId);

    public void updatePaymentStatus(String invoiceId);
}
