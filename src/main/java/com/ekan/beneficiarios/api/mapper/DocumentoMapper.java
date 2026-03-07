package com.ekan.beneficiarios.api.mapper;

import com.ekan.beneficiarios.api.dto.in.DocumentoCreateRequest;
import com.ekan.beneficiarios.api.dto.out.DocumentoResponse;
import com.ekan.beneficiarios.domain.Documento;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DocumentoMapper {
    public DocumentoResponse toResponse(Documento documento){
        return DocumentoResponse.builder()
                .id(documento.getId())
                .tipoDocumento(documento.getTipoDocumento())
                .descricao(documento.getDescricao())
                .dataInclusao(documento.getDataInclusao())
                .dataAtualizacao(documento.getDataAtualizacao())
                .build();
    }

    public Documento toDomain(DocumentoCreateRequest documentoCreateRequest){
        return Documento.builder()
                .tipoDocumento(documentoCreateRequest.getTipoDocumento())
                .descricao(documentoCreateRequest.getDescricao())
                .dataInclusao(LocalDate.now())
                .dataAtualizacao(LocalDate.now())
                .build();
    }
}
