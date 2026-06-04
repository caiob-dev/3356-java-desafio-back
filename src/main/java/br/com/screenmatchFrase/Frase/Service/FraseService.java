package br.com.screenmatchFrase.Frase.Service;

import br.com.screenmatchFrase.Frase.Dto.FraseDTO;
import br.com.screenmatchFrase.Frase.Models.Frase;
import br.com.screenmatchFrase.Frase.Repositories.FraseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FraseService {

    @Autowired
    private FraseRepository fraseRepository;


    public FraseDTO obterFrasesAleatorias() {
        Frase frase = fraseRepository.obterFrasesAleatoriaDoBanco();
        return new FraseDTO(frase.getTitulo(), frase.getFrase(), frase.getPersonagem(), frase.getPoster());
    }
}
