package com.GeradorBoleto.repository;

import com.GeradorBoleto.model.BoletoBancario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BoletoBancarioRepository extends JpaRepository<BoletoBancario, Long> {
    boolean existsByCodigoBarra(String codigoBarra);

}
