package com.example.demo.validator;

import com.example.demo.dtos.credidentials.CredentialDTO;

import java.util.ArrayList;
import java.util.List;

public class CredentialFieldValidator {

    public static List<String> validateInsertOrUpdate(CredentialDTO credidentialDTO) {

        List<String> errors = new ArrayList<>();

        if (credidentialDTO == null) {
            errors.add("credidentialDTO is null");
        }
        else
        {
            if (credidentialDTO.getUsername() == null) {
                errors.add("User name has invalid format");
            }

            if (credidentialDTO.getPassword() == null) {
                errors.add("User password has invalid format");
            }

            if (credidentialDTO.getRole() == null) {
                errors.add("User role name has invalid format");
            }

        }
        return errors;
    }
}
