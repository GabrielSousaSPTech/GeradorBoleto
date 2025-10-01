package com.GeradorBoleto.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record BoletoBancarioDTO(

        @NotBlank(message = "O banco não pode ser nulo, vazio ou conter apenas espaços.")
        @Pattern(regexp = "\\d{3}", message = "O banco deve conter exatamente 3 dígitos.")
        String banco,

        @NotBlank(message = "A agência não pode ser nula, vazia ou conter apenas espaços.")
        @Pattern(regexp = "\\d{4}", message = "A agência deve conter exatamente 4 dígitos.")
        String agencia,

        @NotBlank(message = "A conta não pode ser nula, vazia ou conter apenas espaços.")
        @Pattern(regexp = "\\d{4}", message = "A conta deve conter exatamente 4 dígitos.")
        String conta,

        @NotBlank(message = "O código de barras não pode ser nulo, vazio ou conter apenas espaços.")
        @Pattern(
                regexp = "\\d{5}\\.\\d{5} \\d{5}\\.\\d{6} \\d{5}\\.\\d{6} \\d \\d{14}",
                message = "O código de barras deve seguir o formato correto."
        )
        String codigoBarra,

        @NotNull(message = "O valor não pode ser nulo.")
        @DecimalMin(value = "0.01", message = "O valor deve ser maior ou igual a 0.01.")
        @DecimalMax(value = "10000.00", message = "O valor deve ser menor ou igual a 10000.")
        Double valor,

        @NotNull(message = "A data de vencimento não pode ser nula.")
        @FutureOrPresent(message = "A data de vencimento deve ser hoje ou uma data futura.")
        LocalDate dataVencimento,

        @NotBlank(message = "O nome do pagador não pode ser nulo, vazio ou conter apenas espaços.")
        @Size(min = 3, max = 100, message = "O nome do pagador deve ter entre 3 e 100 caracteres.")
        String nomePagador,

        @NotBlank(message = "O email não pode ser nulo, vazio ou conter apenas espaços.")
        @Email(message = "O email deve ser válido.")
        String email,

        @NotBlank(message = "O CPF não pode ser nulo, vazio ou conter apenas espaços.")
        @Pattern(regexp = "\\d{11}", message = "O CPF deve conter exatamente 11 dígitos.")
        String cpf



) {}
