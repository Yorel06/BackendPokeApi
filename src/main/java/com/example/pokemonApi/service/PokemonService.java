package com.example.pokemonApi.service;
import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;

import com.example.pokemonApi.client.PokemonClient;
import com.example.pokemonApi.dto.PokemonResponseDTO;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@Service
public class PokemonService {
	
	private final PokemonClient pokemonClient;
	private final ObjectMapper objectMapper;
	
	public PokemonService(PokemonClient pokemonClient) {
		this.pokemonClient = pokemonClient;
		this.objectMapper = new ObjectMapper();
	}
	
	public PokemonResponseDTO findPokemon(String name) {
		
		try {
			ResponseEntity<String> response = pokemonClient.getPokemonByName(name);
			
			JsonNode root = objectMapper.readTree(response.getBody());
			
			String pokemonName = root.path("name").asText();
			String image = root.path("sprites").path("front_default").asText();
			
			List<String> types = new ArrayList<>();
			for (JsonNode typeNode : root.path("types")) {
				types.add(typeNode.path("type").path("name").asText());
		 }
			
			List<String> abilities = new ArrayList<>();
			for (JsonNode abilityNode : root.path("abilities")) {
				abilities.add(abilityNode.path("ability").path("name").asText());
			}
		
		return new PokemonResponseDTO(pokemonName, image, types, abilities);
		
	}catch (HttpClientErrorException.NotFound e) {
		throw new RuntimeException("Pokemon no encontrado");
		
	}catch (Exception e) {
		throw new RuntimeException("Error procesado en la informacion");
	
	}
		
	}
	

}
