package com.ekan.beneficiarios.api.controller;

import com.ekan.beneficiarios.api.dto.in.BeneficiarioCreateRequest;
import com.ekan.beneficiarios.api.dto.in.BeneficiarioUpdateRequest;
import com.ekan.beneficiarios.api.dto.out.BeneficiarioResponse;
import com.ekan.beneficiarios.api.dto.out.DocumentoResponse;
import com.ekan.beneficiarios.handler.ErrorApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RequestMapping(value = "/v1/beneficiario")
public interface BeneficiarioAPI {

    @Operation(
            summary = "Cadastrar beneficiário",
            description = "Cria um novo beneficiario no sistema"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Beneficiário criado com sucesso",
                    content = @Content(schema = @Schema(implementation = BeneficiarioResponse.class))),
            @ApiResponse(responseCode = "400", description = "Request Body inválido ou inexistente!",
                    content = @Content(schema = @Schema(implementation = ErrorApiResponse.class))),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor",
                    content = @Content(schema = @Schema(implementation = ErrorApiResponse.class)))
    })
    @Tag(name = "Beneficiários", description = "Endpoints para gerenciamento de beneficiários")
    @PostMapping("/cadastrarBeneficiario")
    @ResponseStatus(HttpStatus.CREATED)
    BeneficiarioResponse cria(@RequestBody @Valid BeneficiarioCreateRequest beneficiarioCreateRequest);

    @Operation(
            summary = "Lista beneficiários cadastrados",
            description = "Lista todos os beneficiários cadastrados no sistema"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de Beneficiários",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = BeneficiarioResponse.class)))),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor",
                    content = @Content(schema = @Schema(implementation = ErrorApiResponse.class)))
    })
    @Tag(name = "Beneficiários", description = "Endpoints para gerenciamento de beneficiários")
    @GetMapping("/exibirTodosBeneficiarios")
    @ResponseStatus(HttpStatus.OK)
    List<BeneficiarioResponse> exibirTodosBeneficiarios();

    @Operation(
            summary = "Lista documentos",
            description = "Lista todos os documentos cadastrados pelo ID do beneficiário!"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de documentos",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = DocumentoResponse.class)))),
            @ApiResponse(responseCode = "404", description = "ID do Beneficiário não existe no sistema",
                    content = @Content(schema = @Schema(implementation = ErrorApiResponse.class))),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor",
                    content = @Content(schema = @Schema(implementation = ErrorApiResponse.class)))
    })
    @Tag(name = "Beneficiários", description = "Endpoints para gerenciamento de beneficiários")
    @GetMapping("/exibirDocumentosBeneficiario/{idBeneficiario}")
    @ResponseStatus(HttpStatus.OK)
    List<DocumentoResponse> exibirDocumentosBeneficiario(@PathVariable UUID idBeneficiario);

    @Operation(
            summary = "Atualiza cadastro",
            description = "Atualiza informações cadastrais pelo ID do beneficiário!"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Dados cadastrais atualizados com sucesso",
                    content = @Content(schema = @Schema())),
            @ApiResponse(responseCode = "400", description = "Request Body inválido ou inexistente!",
                    content = @Content(schema = @Schema(implementation = ErrorApiResponse.class))),
            @ApiResponse(responseCode = "404", description = "ID do Beneficiário não existe no sistema",
                    content = @Content(schema = @Schema(implementation = ErrorApiResponse.class))),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor",
                    content = @Content(schema = @Schema(implementation = ErrorApiResponse.class)))
    })
    @Tag(name = "Beneficiários", description = "Endpoints para gerenciamento de beneficiários")
    @PatchMapping("/atualizarCadastroBeneficiario/{idBeneficiario}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void atualizarCadastroBeneficiario(@PathVariable UUID idBeneficiario,
                                       @RequestBody @Valid BeneficiarioUpdateRequest beneficiarioUpdateRequest);

    @Operation(
            summary = "Deleta cadastro",
            description = "Deleta todas as informações cadastrais e documentos pelo ID do beneficiário!"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Dados cadastrais deletados com sucesso",
                    content = @Content(schema = @Schema())),
            @ApiResponse(responseCode = "404", description = "ID do Beneficiário não existe no sistema",
                    content = @Content(schema = @Schema(implementation = ErrorApiResponse.class))),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor",
                    content = @Content(schema = @Schema(implementation = ErrorApiResponse.class)))
    })
    @Tag(name = "Beneficiários", description = "Endpoints para gerenciamento de beneficiários")
    @DeleteMapping("/deletarBeneficiario/{idBeneficiario}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deletarBeneficiario(@PathVariable UUID idBeneficiario);

}
