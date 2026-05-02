package com.lkef.fsad.exam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.lkef.fsad.exam.model.Invoice;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
}