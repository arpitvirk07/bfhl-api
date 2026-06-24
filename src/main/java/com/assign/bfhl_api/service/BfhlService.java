package com.assign.bfhl_api.service;

import com.assign.bfhl_api.dto.RequestDTO;
import com.assign.bfhl_api.dto.ResponseDTO;

public interface BfhlService {

    ResponseDTO processData(RequestDTO request);
}