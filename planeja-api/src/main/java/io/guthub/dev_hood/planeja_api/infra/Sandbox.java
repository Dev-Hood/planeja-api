package io.guthub.dev_hood.planeja_api.infra;

import io.guthub.dev_hood.planeja_api.dominio.cartao.CartaoRepository;
import io.guthub.dev_hood.planeja_api.dominio.cartao.model.BandeiraCartao;
import io.guthub.dev_hood.planeja_api.dominio.cartao.model.CartaoEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class Sandbox implements CommandLineRunner {

    @Autowired
    private CartaoRepository repository;

    public void salvarCartao(){
        CartaoEntity cartao = new CartaoEntity();
        cartao.setNome("nubank ultravioleta");
        cartao.setBandeira(BandeiraCartao.MASTERCARD);
        cartao.setDataCadastro(LocalDateTime.now());

        repository.save(cartao);
    }


    @Override
    public void run(String... args) throws Exception {
//        salvarCartao();
    }
}
