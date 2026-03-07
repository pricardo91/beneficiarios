package com.ekan.beneficiarios.api.dto.in;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

@Getter
@Builder
@ToString
public class DocumentoCreateRequest {

    @Schema(description = "Tipo do documento", example = "CPF")
    @NotBlank(message = "O tipo do documento é obrigatório")
    private String tipoDocumento;

    @Schema(description = "Número do documento com ou sem ponto", example = "588.957.545-73")
    @NotBlank(message = "A descrição do documento é obrigatória")
    private String descricao;

}
