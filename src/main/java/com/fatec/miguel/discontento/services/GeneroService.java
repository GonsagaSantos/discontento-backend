package com.fatec.miguel.discontento.services;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.stereotype.Service;

@Service
public class GeneroService {

    /**
     * Converte uma string de gêneros separados por vírgula em uma lista de strings limpas.
     * Ex: "Boom Bap, Brazilian Hip Hop" -> ["Boom Bap", "Brazilian Hip Hop"]
     * @param generosString A string de gêneros lida do banco de dados/API.
     * @return Uma lista de strings com os gêneros limpos.
     */
    public List<String> formatarGenerosParaFrontend(String generosString) {
        
        if (generosString == null || generosString.trim().isEmpty()) {
            return List.of();
        }

        return Arrays.stream(generosString.split(",")) // 2. Faz o split pela vírgula
            .map(String::trim)                       // 3. Remove espaços em branco do início/fim de cada item (CRUCIAL!)
            .filter(genero -> !genero.isEmpty())     // 4. Remove strings vazias (caso haja vírgulas extras)
            .collect(Collectors.toList());           // 5. Coleta os resultados em uma List<String>
    }

    public List<String> formatarGenerosUnicos(List<String> listaDeStringsComGeneros) {
        if (listaDeStringsComGeneros == null || listaDeStringsComGeneros.isEmpty()) {
            return List.of();
        }

        return listaDeStringsComGeneros.stream()
            .flatMap(generos -> {
                // 1. Quebra cada string em um Stream de gêneros individuais
                if (generos == null) return Stream.empty();
                return Arrays.stream(generos.split(","));
            })
            .map(String::trim)                       // 2. Limpa o espaço em branco de cada gênero
            .filter(genero -> !genero.isEmpty())     // 3. Remove entradas vazias
            .distinct()                              // 4. ESSENCIAL: Garante que não haja duplicatas
            .sorted()                                // 5. Opcional: Ordena alfabeticamente
            .collect(Collectors.toList());           // 6. Coleta de volta para uma lista
    }
}