package com.example.pokemonApi.dto;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PokemonResponseDTO {
	
	private String name;
	private String image;
	private List<String> types;
	private List<String> abilities;

}
