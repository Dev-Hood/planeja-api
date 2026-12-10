package io.guthub.dev_hood.planeja_api.dominio.cartao.dto;

import io.guthub.dev_hood.planeja_api.dominio.cartao.model.BandeiraCartao;

import java.time.LocalDateTime;

public record CartaoDetalhes (String id, String nome, BandeiraCartao bandeira, LocalDateTime dataCadastro){
}
