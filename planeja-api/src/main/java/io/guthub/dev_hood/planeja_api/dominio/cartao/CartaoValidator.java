package io.guthub.dev_hood.planeja_api.dominio.cartao;

import io.guthub.dev_hood.planeja_api.common.validation.ValidationResult;
import io.guthub.dev_hood.planeja_api.dominio.cartao.dto.CartaoForm;
import org.springframework.stereotype.Component;

@Component
public class CartaoValidator {

    public ValidationResult validar(CartaoForm form){
        var result = ValidationResult.novo();
        return result;
    }
}
