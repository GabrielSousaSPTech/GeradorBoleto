package com.GeradorBoleto.service;

import com.GeradorBoleto.dto.BoletoBancarioDTO;
import com.GeradorBoleto.exception.BoletosNaoEncontradosException;

import com.GeradorBoleto.exception.CodigoBarraDuplicadoException;
import com.GeradorBoleto.model.BoletoBancario;
import com.GeradorBoleto.repository.BoletoBancarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class BoletoBancarioService {

   private final BoletoBancarioRepository repository;


    public BoletoBancarioService(BoletoBancarioRepository repository) {
        this.repository = repository;
    }

    public ResponseEntity<Object>getBoletos(){
        List<BoletoBancario> boletos = repository.findAll();
        if(boletos.isEmpty()){
            throw new BoletosNaoEncontradosException();
        }

        return ResponseEntity.status(200).body(boletos);
    }

    public ResponseEntity<Object> getByIdBoletos(Long id) {
        BoletoBancario boleto = repository.findById(id)
                .orElseThrow(() -> new BoletosNaoEncontradosException(id));

        BoletoBancarioDTO dto = new BoletoBancarioDTO(
                boleto.getBanco(),
                boleto.getAgencia(),
                boleto.getConta(),
                boleto.getCodigoBarra(),
                boleto.getValor(),
                boleto.getDataVencimento(),
                boleto.getNomePagador(),
                boleto.getEmail(),
                boleto.getCpf()
        );

        return ResponseEntity.status(HttpStatus.OK).body(dto);
    }


    public ResponseEntity<Object> createBoleto(BoletoBancarioDTO boleto){
        if (repository.existsByCodigoBarra(boleto.codigoBarra())) {
            throw new CodigoBarraDuplicadoException();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(new BoletoBancario(boleto)));
    }

    public ResponseEntity<Object> deleteBoleto(Long id){
        if(!repository.existsById(id)){
            throw new BoletosNaoEncontradosException(id);
        }

         repository.deleteById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
