package com.freightlink.repository;

import com.freightlink.entity.Invoice;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceRepository extends JpaRepository<Invoice, String> {
    public Invoice findByInvoiceId(String invoiceId);

    public Page<Invoice> findAll(Pageable pageable);
}
