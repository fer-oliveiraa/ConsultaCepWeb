package org.example.ConsultaCepWeb;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CepController {


    private final ConsultaCep consultaCep = new ConsultaCep();


    @GetMapping("/")
    public String paginaInicial() {

        return "index";
    }


    @PostMapping("/consultar-cep")
    public String consultarCep(@RequestParam("cep") String cep, Model model) {


        try {

            Endereco endereco = consultaCep.buscarEndereco(cep);


            model.addAttribute("endereco", endereco);

        } catch (RuntimeException e) {

            model.addAttribute("erro", e.getMessage());
        }


        return "index";
    }
}
