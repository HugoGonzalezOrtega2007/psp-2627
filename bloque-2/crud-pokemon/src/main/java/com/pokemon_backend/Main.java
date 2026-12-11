package com.pokemon_backend;

import com.pokemon_backend.domain.Pokemon;
import com.pokemon_backend.infraestructura.PokemonRepository;
import com.pokemon_backend.infraestructura.SqliteDataSourceConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        DataSource dataSource = new SqliteDataSourceConfig().dataSource();
        JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
        PokemonRepository repo = new PokemonRepository(jdbcTemplate);

        Pokemon pikachu = new Pokemon(12, 25, "pikachu", 35, "electric", 60);
        repo.createPokemon(pikachu);

        Pokemon encontrado = repo.getPokemonById(112);
        if (encontrado != null) {
            System.out.println("\n¡HAS ENCONTRADO A: " + encontrado.getName());
        } else {
            System.out.println("No has encontrado al pokemon");
        }
    }
}