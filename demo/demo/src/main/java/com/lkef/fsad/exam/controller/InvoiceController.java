package com.lkef.fsad.exam.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.lkef.fsad.exam.model.Invoice;
import com.lkef.fsad.exam.service.InvoiceService;

@RestController
@RequestMapping("/invoice")
public class InvoiceController {

    @Autowired
    private InvoiceService service;

    // POST → Add Invoice
    @PostMapping
    public Invoice addInvoice(@RequestBody Invoice invoice) {
        return service.saveInvoice(invoice);
    }

    // GET → Fetch All Invoices
    @GetMapping
    public List<Invoice> getInvoices() {
        return service.getAllInvoices();
    }
}