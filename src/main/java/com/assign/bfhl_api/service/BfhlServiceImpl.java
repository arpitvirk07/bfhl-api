package com.assign.bfhl_api.service;

import com.assign.bfhl_api.dto.RequestDTO;
import com.assign.bfhl_api.dto.ResponseDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    @Override
    public ResponseDTO processData(RequestDTO request) {

        List<String> evenNumbers = new ArrayList<>();
        List<String> oddNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();

        long sum = 0;

        StringBuilder letters = new StringBuilder();

        for (String item : request.getData()) {

            if (item.matches("\\d+")) {

                int num = Integer.parseInt(item);

                if (num % 2 == 0) {
                    evenNumbers.add(item);
                } else {
                    oddNumbers.add(item);
                }

                sum += num;
            }

            else if (item.matches("[a-zA-Z]+")) {

                alphabets.add(item.toUpperCase());

                letters.append(item);
            }

            else {

                specialCharacters.add(item);
            }
        }

        String concatString = buildConcatString(
                letters.toString()
        );

        ResponseDTO response = new ResponseDTO();

        response.setIs_success(true);

        response.setUser_id("arpit_kaur_24062026");
        response.setEmail("arpitvirk07@gmail.com");
        response.setRoll_number("2310993789");

        response.setEven_numbers(evenNumbers);
        response.setOdd_numbers(oddNumbers);

        response.setAlphabets(alphabets);
        response.setSpecial_characters(specialCharacters);

        response.setSum(String.valueOf(sum));

        response.setConcat_string(concatString);

        return response;
    }

    private String buildConcatString(String str) {

        String reversed =
                new StringBuilder(str)
                        .reverse()
                        .toString();

        StringBuilder result =
                new StringBuilder();

        for (int i = 0; i < reversed.length(); i++) {

            char ch = reversed.charAt(i);

            if (i % 2 == 0) {
                result.append(
                        Character.toUpperCase(ch)
                );
            } else {
                result.append(
                        Character.toLowerCase(ch)
                );
            }
        }

        return result.toString();
    }
}