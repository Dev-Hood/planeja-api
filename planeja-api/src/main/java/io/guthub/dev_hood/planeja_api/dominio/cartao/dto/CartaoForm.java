package io.guthub.dev_hood.planeja_api.dominio.cartao.dto;

import io.guthub.dev_hood.planeja_api.dominio.cartao.model.BandeiraCartao;

public record CartaoForm(String nome, BandeiraCartao bandeira) {
}
