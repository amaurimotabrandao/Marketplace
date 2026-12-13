package com.amb.marketplace.identity.controller;

import com.amb.marketplace.base.BaseController;
import com.amb.marketplace.identity.dto.request.UserRequest;
import com.amb.marketplace.identity.dto.response.UserResponse;
import com.amb.marketplace.identity.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/v1/user")
public class UserController extends BaseController {

    private final UserService service;

    @PostMapping
    public ResponseEntity<?> save(@RequestBody UserRequest request) {
        UserResponse save = service.save(request);
        return ResponseEntity.ok(save);
    }
}
