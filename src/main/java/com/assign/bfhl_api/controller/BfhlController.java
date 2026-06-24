package com.assign.bfhl_api.controller;

import com.assign.bfhl_api.dto.RequestDTO;
import com.assign.bfhl_api.dto.ResponseDTO;
import com.assign.bfhl_api.service.BfhlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bfhl")
public class BfhlController {

    @Autowired
    private BfhlService bfhlService;
    @GetMapping("/health")
public String health() {
    return "OK";
}

    @PostMapping
    public ResponseEntity<ResponseDTO> processData(
            @RequestBody RequestDTO request) {

        return ResponseEntity.ok(
                bfhlService.processData(request)
        );
    }
}