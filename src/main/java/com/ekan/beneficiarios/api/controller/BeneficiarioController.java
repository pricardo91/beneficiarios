package com.ekan.beneficiarios.api.controller;

import com.ekan.beneficiarios.api.dto.in.BeneficiarioCreateRequest;
import com.ekan.beneficiarios.api.dto.in.BeneficiarioUpdateRequest;
import com.ekan.beneficiarios.api.dto.out.BeneficiarioResponse;
import com.ekan.beneficiarios.api.dto.out.DocumentoResponse;
import com.ekan.beneficiarios.service.BeneficiarioService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@Slf4j
@RequiredArgsConstructor
public class BeneficiarioController implements BeneficiarioAPI {

    private final BeneficiarioService beneficiarioService;


    @Override
    public BeneficiarioResponse cria(BeneficiarioCreateRequest beneficiarioCreateRequest) {
        log.info("[start] - {} - criando beneficiários", getClass().getSimpleName());
        BeneficiarioResponse beneficiarioSalvo = beneficiarioService.criarNovoBeneficiario(beneficiarioCreateRequest);
        log.info("[end] - {} - criando beneficiários", getClass().getSimpleName());
        return beneficiarioSalvo;
    }

    @Override
    public List<BeneficiarioResponse> exibirTodosBeneficiarios() {
        log.info("[start] - {} - buscando todos os beneficiários", getClass().getSimpleName());
        List<BeneficiarioResponse> beneficiarioList = beneficiarioService.exibirTodos();
        log.info("[end] - {} - {} beneficiários na lista", getClass().getSimpleName(), beneficiarioList.size());
        return beneficiarioList;
    }

    @Override
    public List<DocumentoResponse> exibirDocumentosBeneficiario(UUID idBeneficiario) {
        log.info("[start] - {} - listando todos os documentos do beneficiário", getClass().getSimpleName());
        List<DocumentoResponse> documentoList = beneficiarioService.exibirTodosDocumentos(idBeneficiario);
        log.info("[end] - {} - {} documentos na lista do beneficiario", getClass().getSimpleName(), documentoList.size());
        return documentoList;
    }

    @Override
    public void atualizarCadastroBeneficiario(UUID idBeneficiario, BeneficiarioUpdateRequest beneficiarioUpdateRequest) {
        log.info("[start] - {} - atualizando os dados cadastrais do beneficiario", getClass().getSimpleName());
        beneficiarioService.atualizarCadastroBeneficiario(idBeneficiario, beneficiarioUpdateRequest);
        log.info("[end] - {} - atualizando os dados cadastrais do beneficiario", getClass().getSimpleName());
    }

    @Override
    public void deletarBeneficiario(UUID idBeneficiario) {
        log.info("[start] - {} - deletando os dados cadastrais do beneficiario", getClass().getSimpleName());
        beneficiarioService.deletarBeneficiario(idBeneficiario);
        log.info("[end] - {} - deletando os dados cadastrais do beneficiario", getClass().getSimpleName());
    }
}
