package io.guthub.dev_hood.planeja_api.common.exceptions;

import java.util.List;

import io.guthub.dev_hood.planeja_api.common.validation.CampoInvalido;

public class ValidationException extends RuntimeException {
    private  List<CampoInvalido> camposInvalidos;

    public ValidationException(List<CampoInvalido> camposInvalidos) {
        this.camposInvalidos = camposInvalidos;
        super("Erro de validação");
    }

    public List<CampoInvalido> getCamposInvalidos() {
        return camposInvalidos;
    }
}
