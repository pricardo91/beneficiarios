package com.ekan.beneficiarios.exception;

import com.ekan.beneficiarios.handler.APIException;
import org.springframework.http.HttpStatus;

import java.util.UUID;

public class BeneficiarioNotFoundException extends APIException {

    public BeneficiarioNotFoundException(UUID idBeneficiario){
        super(
                HttpStatus.NOT_FOUND,
                "Beneficiário não encontrado com o ID: " + idBeneficiario,
                "Por favor, insira um ID de Beneficiario existente!",
                null
        );
    }
}