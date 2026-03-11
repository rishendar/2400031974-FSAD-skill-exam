package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.model.SupplierOrder;
import com.klef.fsad.exam.service.SupplierOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/supplierorders")
public class SupplierOrderController {

    @Autowired
    private SupplierOrderService supplierOrderService;

    // -----------------------------------------------
    // POST - Add SupplierOrder (ID must be provided manually)
    // URL: POST http://localhost:8080/api/supplierorders/add
    // -----------------------------------------------
    @PostMapping("/add")
    public ResponseEntity<?> addSupplierOrder(@RequestBody SupplierOrder supplierOrder) {
        if (supplierOrder.getSupplierOrderId() == null) {
            return ResponseEntity
                    .badRequest()
                    .body("Error: SupplierOrder ID must not be null. Please provide an ID.");
        }
        SupplierOrder saved = supplierOrderService.addSupplierOrder(supplierOrder);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // -----------------------------------------------
    // GET - Get All SupplierOrders
    // URL: GET http://localhost:8080/api/supplierorders/all
    // -----------------------------------------------
    @GetMapping("/all")
    public ResponseEntity<List<SupplierOrder>> getAllSupplierOrders() {
        List<SupplierOrder> orders = supplierOrderService.getAllSupplierOrders();
        return ResponseEntity.ok(orders);
    }

    // -----------------------------------------------
    // GET - Get SupplierOrder by ID
    // URL: GET http://localhost:8080/api/supplierorders/{id}
    // -----------------------------------------------
    @GetMapping("/{id}")
    public ResponseEntity<?> getSupplierOrderById(@PathVariable Long id) {
        Optional<SupplierOrder> order = supplierOrderService.getSupplierOrderById(id);
        if (order.isPresent()) {
            return ResponseEntity.ok(order.get());
        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("SupplierOrder with ID " + id + " not found.");
        }
    }
}
