package com.assign.bfhl_api;

import com.assign.bfhl_api.dto.RequestDTO;
import com.assign.bfhl_api.dto.ResponseDTO;
import com.assign.bfhl_api.service.BfhlService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class BfhlServiceTest {

    @Autowired
    private BfhlService bfhlService;

    @Test
    void testEvenNumbers() {

        RequestDTO request = new RequestDTO();
        request.setData(List.of("2", "3", "4"));

        ResponseDTO response =
                bfhlService.processData(request);

        assertEquals(
                List.of("2", "4"),
                response.getEven_numbers()
        );
    }
}