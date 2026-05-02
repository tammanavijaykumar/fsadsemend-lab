package com.lkef.fsad.exam.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lkef.fsad.exam.model.Invoice;
import com.lkef.fsad.exam.repository.InvoiceRepository;

@Service
public class InvoiceService {

    @Autowired
    private InvoiceRepository repo;

    // Add Invoice
    public Invoice saveInvoice(Invoice invoice) {
        return repo.save(invoice);
    }

    // Get All Invoices
    public List<Invoice> getAllInvoices() {
        return repo.findAll();
    }
}