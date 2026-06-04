package br.com.screenmatchFrase.Frase.Controllers;

import br.com.screenmatchFrase.Frase.Dto.FraseDTO;
import br.com.screenmatchFrase.Frase.Service.FraseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/series")
public class FraseController {

    @Autowired
    private FraseService fraseService;

    @GetMapping("/frases")
    public FraseDTO obterFrasesAleatorias() {
        return fraseService.obterFrasesAleatorias();
    }
}
