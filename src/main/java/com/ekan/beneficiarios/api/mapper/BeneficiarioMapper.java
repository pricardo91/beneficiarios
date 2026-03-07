package com.ekan.beneficiarios.api.mapper;


import com.ekan.beneficiarios.api.dto.in.BeneficiarioCreateRequest;
import com.ekan.beneficiarios.api.dto.out.BeneficiarioResponse;
import com.ekan.beneficiarios.domain.Beneficiario;
import com.ekan.beneficiarios.domain.Documento;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class BeneficiarioMapper {

    public BeneficiarioResponse toResponse(Beneficiario beneficiario) {
        return BeneficiarioResponse.builder()
                .id(beneficiario.getId())
                .nome(beneficiario.getNome())
                .telefone(beneficiario.getTelefone())
                .dataNascimento(beneficiario.getDataNascimento())
                .dataInclusao(beneficiario.getDataInclusao())
                .dataAtualizacao(beneficiario.getDataAtualizacao())
                .build();
    }

    public Beneficiario toDomain(BeneficiarioCreateRequest beneficiarioCreateRequest) {
        return Beneficiario.builder()
                .nome(beneficiarioCreateRequest.getNome())
                .telefone(beneficiarioCreateRequest.getTelefone())
                .dataNascimento(beneficiarioCreateRequest.getDataNascimento())
                .dataInclusao(LocalDate.now())
                .dataAtualizacao(LocalDate.now())
                .build();
    }
}
