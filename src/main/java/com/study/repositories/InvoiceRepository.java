package com.study.repositories;

import com.study.models.Invoice;

import java.util.HashMap;
import java.util.Map;

public class InvoiceRepository {
    private final Map<Long, Invoice> invoiceMap = new HashMap<>();
    private Long counter = 1L;
    public Invoice findById(Long id) {
        return invoiceMap.get(id);
    }
    public Invoice save(Invoice invoice) {
        if(invoice.getId() == null){
            invoice.setId(counter++);
        }
        invoiceMap.put(invoice.getId(), invoice);
        return invoice;
    }
}
