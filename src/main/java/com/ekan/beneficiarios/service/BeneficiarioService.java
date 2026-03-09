package com.ekan.beneficiarios.service;

import com.ekan.beneficiarios.api.dto.in.BeneficiarioCreateRequest;
import com.ekan.beneficiarios.api.dto.in.BeneficiarioUpdateRequest;
import com.ekan.beneficiarios.api.dto.out.BeneficiarioResponse;
import com.ekan.beneficiarios.api.dto.out.DocumentoResponse;
import com.ekan.beneficiarios.api.mapper.BeneficiarioMapper;
import com.ekan.beneficiarios.api.mapper.DocumentoMapper;
import com.ekan.beneficiarios.domain.Beneficiario;
import com.ekan.beneficiarios.exception.BeneficiarioNotFoundException;
import com.ekan.beneficiarios.repository.BeneficiarioRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class BeneficiarioService {
    private final BeneficiarioRepository beneficiarioRepository;
    private final BeneficiarioMapper beneficiarioMapper;
    private final DocumentoMapper documentoMapper;


    public List<BeneficiarioResponse> exibirTodos() {

        log.info("[start] - {} - exibirTodos", getClass().getSimpleName());

        List<BeneficiarioResponse> beneficiarioResponseList = beneficiarioRepository.findAll()
                .stream()
                .map(beneficiarioMapper::toResponse)
                .toList();

        log.info("[end] - {} - exibirTodos", getClass().getSimpleName());
        return beneficiarioResponseList;
    }

    @Transactional
    public BeneficiarioResponse criarNovoBeneficiario(BeneficiarioCreateRequest request) {

        log.info("[start] - {} - criarNovoBeneficiario", getClass().getSimpleName());
        Beneficiario beneficiario = beneficiarioMapper.toDomain(request);

        request.getDocumentos()
                .stream()
                .map(documentoMapper::toDomain)
                .forEach(beneficiario::adicionarDocumento);

        Beneficiario salvo = beneficiarioRepository.save(beneficiario);

        log.info("[end] - {} - criarNovoBeneficiario", getClass().getSimpleName());
        return beneficiarioMapper.toResponse(salvo);
    }

    public List<DocumentoResponse> exibirTodosDocumentos(UUID idBeneficiario) {
        log.info("[start] - {} - exibirTodosDocumentos", getClass().getSimpleName());

        Beneficiario beneficiario = buscaBeneficiarioPorId(idBeneficiario);

        log.info("[end] - {} - exibirTodosDocumentos", getClass().getSimpleName());

        return beneficiario.getDocumentos()
                .stream()
                .map(documentoMapper::toResponse)
                .toList();
    }

    private Beneficiario buscaBeneficiarioPorId(UUID idBeneficiario) {
        log.info("buscaBeneficiarioPorId - {}", idBeneficiario);
        return beneficiarioRepository.findById(idBeneficiario)
                .orElseThrow(() -> new BeneficiarioNotFoundException(idBeneficiario));
    }

    public void atualizarCadastroBeneficiario(UUID idBeneficiario, BeneficiarioUpdateRequest beneficiarioUpdateRequest) {

        log.info("[start] - {} - atualizarCadastroBeneficiario", getClass().getSimpleName());
        Beneficiario beneficiario = buscaBeneficiarioPorId(idBeneficiario);

        beneficiario.setNome(beneficiarioUpdateRequest.getNome());
        beneficiario.setTelefone(beneficiarioUpdateRequest.getTelefone());
        beneficiario.setDataNascimento(beneficiarioUpdateRequest.getDataNascimento());
        beneficiario.setDataAtualizacao(LocalDate.now());

        beneficiarioRepository.save(beneficiario);

        log.info("[end] - {} - atualizarCadastroBeneficiario", getClass().getSimpleName());
    }

    @Transactional
    public void deletarBeneficiario(UUID idBeneficiario) {
        log.info("[start] - {} - deletarBeneficiario", getClass().getSimpleName());
        Beneficiario beneficiario = buscaBeneficiarioPorId(idBeneficiario);
        beneficiarioRepository.delete(beneficiario);
        log.info("[end] - {} - deletarBeneficiario", getClass().getSimpleName());
    }
}
