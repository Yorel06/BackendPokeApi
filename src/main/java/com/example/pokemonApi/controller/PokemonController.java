package com.example.pokemonApi.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.pokemonApi.dto.PokemonResponseDTO;
import com.example.pokemonApi.service.PokemonService;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/pokemon")
public class PokemonController {
	
	private final PokemonService pokemonService;
	
	public PokemonController(PokemonService pokemonService) {
		this.pokemonService = pokemonService;
	}
	
	@GetMapping("/{name}")
	public ResponseEntity<PokemonResponseDTO> getPokemon(@PathVariable String name){
		return ResponseEntity.ok(pokemonService.findPokemon(name));
	}

}
