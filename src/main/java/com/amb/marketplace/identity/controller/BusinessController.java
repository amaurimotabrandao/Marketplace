package com.amb.marketplace.identity.controller;

import com.amb.marketplace.base.BaseController;
import com.amb.marketplace.identity.dto.request.BusinessRequest;
import com.amb.marketplace.identity.dto.response.BusinessResponse;
import com.amb.marketplace.identity.service.BusinessService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/business")
@RequiredArgsConstructor
public class BusinessController extends BaseController {

    private final BusinessService service;

    @PostMapping
    public ResponseEntity<?> save(@RequestBody BusinessRequest request) {
        BusinessResponse save = service.save(request);
        return ResponseEntity.ok(save);
    }

}
