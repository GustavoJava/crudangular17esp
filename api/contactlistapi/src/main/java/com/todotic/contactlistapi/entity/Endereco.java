package com.todotic.contactlistapi.entity;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Builder
@Table(name = "endereco")
public class Endereco {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "cep", nullable = false, length = 9)
    private String cep;

    @Column(name = "logradouro", nullable = false, length = 255)
    private String logradouro;

    // Opcional: muitos endereços não possuem complemento
    @Column(name = "complemento", length = 255)
    private String complemento;

    // Opcional
    @Column(name = "unidade", length = 255)
    private String unidade;

    @Column(name = "bairro", nullable = false, length = 255)
    private String bairro;

    @Column(name = "localidade", nullable = false, length = 255)
    private String localidade;

    @Column(name = "uf", nullable = false, length = 2)
    private String uf;

    // Campos opcionais retornados pelas APIs de CEP (ex.: ViaCEP)
    @Column(name = "estado", length = 255)
    private String estado;

    @Column(name = "regiao", length = 255)
    private String regiao;

    @Column(name = "ibge", length = 255)
    private String ibge;

    @Column(name = "gia", length = 255)
    private String gia;

    @Column(name = "ddd", nullable = false, length = 2)
    private String ddd;

    @Column(name = "siafi", length = 255)
    private String siafi;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Endereco other)) return false;
        return id != null && Objects.equals(id, other.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}