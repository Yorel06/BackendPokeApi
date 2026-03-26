package com.example.pokemonApi.client;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class PokemonClient {
	
	private final RestTemplate restTemplate;
	
	private static final String BASE_URL = "https://pokeapi.co/api/v2/pokemon/";
	
	public PokemonClient(RestTemplate restTemplate) {
		this.restTemplate = restTemplate;
	}
	
	public ResponseEntity<String> getPokemonByName( String name){
		String url = BASE_URL + name.toLowerCase();
		return restTemplate.getForEntity(url, String.class);
	}

}
