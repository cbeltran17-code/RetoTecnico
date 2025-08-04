package pe.com.retotecnico.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.com.retotecnico.dto.PalabraRequestDTO;
import pe.com.retotecnico.dto.PalabraResponseDTO;
import pe.com.retotecnico.service.PalindromoService;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api/palindromos")
@RequiredArgsConstructor
public class PalindromoController {

    private final PalindromoService service;

    @PostMapping
    public Flux<PalabraResponseDTO> verificarPalindromos(@RequestBody @Valid PalabraRequestDTO palabraRequest) {
        return Flux.fromIterable(palabraRequest.palabras())
                .flatMap(service::verificarPalindromo);
    }
}