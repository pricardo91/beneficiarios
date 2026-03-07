package com.ekan.beneficiarios.repository;

import com.ekan.beneficiarios.domain.Beneficiario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;


public interface BeneficiarioRepository extends JpaRepository<Beneficiario, UUID> {

}
