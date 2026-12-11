package com.pokemon_backend.infraestructura;

import com.pokemon_backend.domain.Pokemon;
import org.springframework.web.bind.annotation.*;
import java.util.List;

public class PokemonController {
    private final PokemonRepository pokemonRepository;

    public PokemonController(PokemonRepository pokemonRepository) {
        this.pokemonRepository = pokemonRepository;
    }

    public List<Pokemon> getPokemon() {
        return pokemonRepository.getPokemon();
    }
}