package io.guthub.dev_hood.planeja_api.dominio.cartao;

import io.guthub.dev_hood.planeja_api.common.validation.CampoInvalido;
import io.guthub.dev_hood.planeja_api.common.validation.ValidationResult;
import io.guthub.dev_hood.planeja_api.dominio.cartao.dto.CartaoForm;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor 
public class CartaoValidator {

    private final CartaoRepository repository;

    
    public ValidationResult validar(CartaoForm form){
        var result = ValidationResult.novo();
        
        if(repository.findByNome(form.nome()).isPresent()){
            result.add(new CampoInvalido("nome", "Já existe um cartão com esse nome"));
        }

        return result;
    }
}
