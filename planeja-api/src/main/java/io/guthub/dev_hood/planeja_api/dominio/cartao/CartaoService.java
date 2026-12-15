package io.guthub.dev_hood.planeja_api.dominio.cartao;

import io.guthub.dev_hood.planeja_api.common.exceptions.ValidationException;
import io.guthub.dev_hood.planeja_api.dominio.cartao.dto.CartaoDetalhes;
import io.guthub.dev_hood.planeja_api.dominio.cartao.dto.CartaoForm;
import io.guthub.dev_hood.planeja_api.dominio.cartao.mapper.CartaoMapper;
import io.guthub.dev_hood.planeja_api.dominio.cartao.model.CartaoEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class CartaoService {

    private final CartaoValidator validator;
    private final CartaoRepository repository;
    private final CartaoMapper mapper;

    public CartaoDetalhes criar (CartaoForm form) {
        var result = validator.validar(form);

        if(result.IsInvalido()){
            throw new ValidationException(result.getCamposInvalidos());
        }
        CartaoEntity entity = mapper.toEntity(form);
        repository.save(entity);
        return mapper.toDetalhes(entity);
    }

}
