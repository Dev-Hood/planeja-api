package io.guthub.dev_hood.planeja_api.dominio.cartao;

import io.guthub.dev_hood.planeja_api.dominio.cartao.dto.CartaoDetalhes;
import io.guthub.dev_hood.planeja_api.dominio.cartao.dto.CartaoForm;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("cartoes")
@RequiredArgsConstructor
public class CartaoController {

    private final CartaoService service;

    @PostMapping
    public ResponseEntity<CartaoDetalhes> criar(@RequestBody CartaoForm novo){
        CartaoDetalhes detahles = service.criar(novo);
        return ResponseEntity.status(HttpStatus.CREATED).body(detahles);
    }
}
