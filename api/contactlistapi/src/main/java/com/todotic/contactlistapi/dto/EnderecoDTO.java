package com.todotic.contactlistapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EnderecoDTO {

    private Integer id;

    @NotBlank(message = "CEP é obrigatório")
    @Pattern(regexp = "^\\d{5}-?\\d{3}$", message = "CEP em formato inválido. Use 00000-000 ou 00000000")
    @Size(max = 9, message = "CEP deve ter no máximo 9 caracteres")
    private String cep;

    @NotBlank(message = "Logradouro é obrigatório")
    @Size(max = 255, message = "Logradouro deve ter no máximo 255 caracteres")
    private String logradouro;

    @Size(max = 255, message = "Complemento deve ter no máximo 255 caracteres")
    private String complemento;

    @Size(max = 255, message = "Unidade deve ter no máximo 255 caracteres")
    private String unidade;

    @NotBlank(message = "Bairro é obrigatório")
    @Size(max = 255, message = "Bairro deve ter no máximo 255 caracteres")
    private String bairro;

    @NotBlank(message = "Localidade é obrigatória")
    @Size(max = 255, message = "Localidade deve ter no máximo 255 caracteres")
    private String localidade;

    @NotBlank(message = "UF é obrigatória")
    @Pattern(regexp = "^[A-Za-z]{2}$", message = "UF deve conter exatamente 2 letras")
    private String uf;

    @Size(max = 255, message = "Estado deve ter no máximo 255 caracteres")
    private String estado;

    @Size(max = 255, message = "Região deve ter no máximo 255 caracteres")
    private String regiao;

    @Size(max = 255, message = "IBGE deve ter no máximo 255 caracteres")
    private String ibge;

    @Size(max = 255, message = "GIA deve ter no máximo 255 caracteres")
    private String gia;

    @NotBlank(message = "DDD é obrigatório")
    @Pattern(regexp = "^\\d{2}$", message = "DDD deve conter exatamente 2 dígitos")
    private String ddd;

    @Size(max = 255, message = "SIAFI deve ter no máximo 255 caracteres")
    private String siafi;
}