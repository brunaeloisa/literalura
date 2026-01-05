package br.com.alura.literalura.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.CollectionType;

import java.util.ArrayList;
import java.util.List;

public class DataConverter implements IDataConverter {
    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public <T> List<T> getResults(String json, Class<T> object) {
        CollectionType list = mapper.getTypeFactory()
                .constructCollectionType(List.class, object);

        try {
            JsonNode root = mapper.readTree(json);
            json = root.get("results").toString();
            return mapper.readValue(json, list);
        } catch (NullPointerException e) {
            return new ArrayList<>();
        } catch (JsonProcessingException e) {
            System.out.println("Erro ao processar a resposta da API (JSON inválido)");
            return new ArrayList<>();
        }
    }

    @Override
    public <T> T getData(String json, Class<T> object) {
        try {
            return mapper.readValue(json, object);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
