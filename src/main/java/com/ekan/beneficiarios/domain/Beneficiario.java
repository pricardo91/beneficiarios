package com.ekan.beneficiarios.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Beneficiario {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String nome;
    private String telefone;
    private LocalDate dataNascimento;
    private LocalDate dataInclusao;
    private LocalDate dataAtualizacao;

    @OneToMany(mappedBy = "beneficiario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Documento> documentos = new ArrayList<>();

    public void adicionarDocumento(Documento doc) {
        if (doc == null) {
            throw new IllegalArgumentException("Documentos vazios");
        }
        if (existeDocumento(doc)) {
            throw new IllegalArgumentException("Documento com número já existente para este beneficiário");
        }

        doc.setBeneficiario(this);
        this.documentos.add(doc);
    }

    public void removerDocumento(Documento doc) {
        if (doc == null) {
            throw new IllegalArgumentException("Sem documentos para remover");
        }
        doc.setBeneficiario(null);
        this.documentos.remove(doc);
    }

    public boolean existeDocumento(Documento doc) {
        if (doc == null) {
            throw new IllegalArgumentException("Documento deve ser informado para validação!");
        }
        return documentos.stream().anyMatch(
                d -> d.getDescricao().equals(doc.getDescricao()) &&
                                d.getTipoDocumento().equals(doc.getTipoDocumento())
        );

    }
}
