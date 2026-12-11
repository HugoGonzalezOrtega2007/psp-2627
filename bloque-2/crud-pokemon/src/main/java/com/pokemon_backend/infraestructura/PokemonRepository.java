package com.pokemon_backend.infraestructura;

import com.pokemon_backend.domain.Pokemon;
import jakarta.annotation.PostConstruct;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PokemonRepository {

    private final JdbcTemplate jdbcTemplate;

    public PokemonRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @PostConstruct
    public void init() {
        jdbcTemplate.execute("""
            CREATE TABLE IF NOT EXISTS pokemon (
                id INTEGER PRIMARY KEY,
                name TEXT NOT NULL,
                type TEXT NOT NULL,
                base_experience INTEGER,
                "order" INTEGER,
                weight INTEGER
            )
        """);
    }

    public void createPokemon(Pokemon pokemon) {
        String sql = "INSERT INTO pokemon (id, name, type, base_experience, \"order\", weight) VALUES (?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(
                sql,
                pokemon.getId(),
                pokemon.getName(),
                pokemon.getType(),
                pokemon.getBar_experience(),
                pokemon.getOrder(),
                pokemon.getWeight()
        );
    }

    public List<Pokemon> getPokemon() {
        String sql = "SELECT id, name, type, base_experience, \"order\", weight FROM pokemon";
        return jdbcTemplate.query(sql, (rs, rowNum) -> new Pokemon(
                rs.getInt("base_experience"),
                rs.getInt("id"),
                rs.getString("name"),
                rs.getInt("order"),
                rs.getString("type"),
                rs.getInt("weight")
        ));
    }

    public Pokemon getPokemonById(int id) {
        String sql = "SELECT id, name, type, base_experience, \"order\", weight FROM pokemon WHERE id = ?";
        List<Pokemon> results = jdbcTemplate.query(sql, (rs, rowNum) -> new Pokemon(
                rs.getInt("base_experience"),
                rs.getInt("id"),
                rs.getString("name"),
                rs.getInt("order"),
                rs.getString("type"),
                rs.getInt("weight")
        ), id);
        return results.isEmpty() ? null : results.get(0);
    }

    public void updatePokemon(Pokemon pokemon) {
        String sql = "UPDATE pokemon SET name = ?, type = ?, base_experience = ?, \"order\" = ?, weight = ? WHERE id = ?";
        jdbcTemplate.update(
                sql,
                pokemon.getName(),
                pokemon.getType(),
                pokemon.getBar_experience(),
                pokemon.getOrder(),
                pokemon.getWeight(),
                pokemon.getId()
        );
    }

    public void deletePokemon(int id) {
        String sql = "DELETE FROM pokemon WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}