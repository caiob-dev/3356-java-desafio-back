package br.com.screenmatchFrase.Frase.Repositories;

import br.com.screenmatchFrase.Frase.Dto.FraseDTO;
import br.com.screenmatchFrase.Frase.Models.Frase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface FraseRepository extends JpaRepository<Frase, Long> {
    @Query("SELECT f FROM Frase f ORDER BY function('random') limit 1")
    Frase obterFrasesAleatoriaDoBanco();
}
