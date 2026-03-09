package com.ekan.beneficiarios.api.dto.in;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDate;
import java.util.List;

@Getter
@Builder
public class BeneficiarioCreateRequest {

    @Schema(description = "Nome completo do funcionário", example = "Ricardo Silva")
    @NotBlank(message = "O nome é obrigatório")
    @Size(min = 3, max = 100, message = "O nome deve conter entre 3 e 100 carateres")
    private String nome;

    @Schema(description = "Número de telefone do usuário", example = "11982971929")
    @NotBlank(message = "Telefone é obrigatório")
    @Pattern(regexp = "\\d{10,11}", message = "Telefone deve conter 10 ou 11 dígitos")
    private String telefone;

    @Schema(description = "Data de nascimento do beneficiário", example = "1990-01-15")
    @NotNull(message = "Data de nascimento é obrigatória")
    @Past(message = "Data de nascimento deve ser uma data no passado")
    private LocalDate dataNascimento;

    @NotEmpty(message = "Pelo menos um documento é obrigatório")
    private List<DocumentoCreateRequest> documentos;
}
