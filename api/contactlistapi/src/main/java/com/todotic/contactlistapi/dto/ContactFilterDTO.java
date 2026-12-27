package com.todotic.contactlistapi.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContactFilterDTO {

    private String name;       // filtro específico por nome (opcional)
    private String email;      // filtro específico por e-mail (opcional)
    private String uf;         // espelha endereco.uf (opcional)
    private String localidade; // espelha endereco.localidade (opcional)

    public void normalize() {
        name = normalizeBlank(name);
        email = normalizeBlank(email);
        uf = (normalizeBlank(uf) == null) ? null : uf.trim().toUpperCase();
        localidade = normalizeBlank(localidade);
    }

    public boolean hasName() {
        return name != null;
    }

    public boolean hasEmail() {
        return email != null;
    }

    public boolean hasUf() {
        return uf != null;
    }

    public boolean hasLocalidade() {
        return localidade != null;
    }

    public boolean isEmpty() {
        return !hasName() && !hasEmail() && !hasUf() && !hasLocalidade();
    }

    private String normalizeBlank(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}