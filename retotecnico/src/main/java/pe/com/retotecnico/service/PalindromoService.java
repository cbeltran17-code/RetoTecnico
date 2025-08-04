package pe.com.retotecnico.service;

import org.springframework.stereotype.Service;
import pe.com.retotecnico.dto.PalabraResponseDTO;
import pe.com.retotecnico.utils.Constantes;
import reactor.core.publisher.Mono;

@Service
public class PalindromoService {

    public Mono<PalabraResponseDTO> verificarPalindromo(String palabra) {
        boolean esPalindromo = palabra.equalsIgnoreCase(new StringBuilder(palabra).reverse().toString());
        String resultado = palabra + (esPalindromo ? Constantes.ES_PALINDROMO : Constantes.NO_ES_PALINDROMO);
        return Mono.just(new PalabraResponseDTO(palabra, resultado));
    }
}