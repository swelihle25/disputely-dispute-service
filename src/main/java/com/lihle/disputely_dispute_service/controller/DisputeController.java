//package com.lihle.disputely_dispute_service.controller;
//
//import com.lihle.disputely_dispute_service.dto.DisputeRequest;
//import com.lihle.disputely_dispute_service.dto.DisputeResponse;
//import com.lihle.disputely_dispute_service.service.DisputeService;
//import jakarta.validation.Valid;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/disputes")
//public class DisputeController {
//
//    private final DisputeService service;
//
//    public DisputeController(DisputeService service) {
//        this.service = service;
//    }
//
//    @PostMapping
//    public DisputeResponse disputeTransaction(@Valid @RequestBody DisputeRequest request) {
//        return service.createDispute(request);
//    }
//
//    @GetMapping("customers/{customerId}/accounts/{accountNumber}")
//    public List<DisputeResponse> getDisputes(@PathVariable String customerId, @PathVariable String accountNumber) {
//        return service.getDisputesForAccount(customerId, accountNumber);
//    }
//}