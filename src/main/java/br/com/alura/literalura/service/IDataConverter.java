package br.com.alura.literalura.service;

import java.util.List;

public interface IDataConverter {
    <T> List<T> getResults(String json, Class<T> object);
    <T> T getData(String json, Class<T> object);
}
