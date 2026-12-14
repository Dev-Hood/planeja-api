package io.guthub.dev_hood.planeja_api.dominio.cartao.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import io.guthub.dev_hood.planeja_api.dominio.cartao.dto.CartaoDetalhes;
import io.guthub.dev_hood.planeja_api.dominio.cartao.dto.CartaoForm;
import io.guthub.dev_hood.planeja_api.dominio.cartao.model.CartaoEntity;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CartaoMapper {
    CartaoEntity toEntity(CartaoForm form);

    CartaoDetalhes toDetalhes(CartaoEntity entity);

}
