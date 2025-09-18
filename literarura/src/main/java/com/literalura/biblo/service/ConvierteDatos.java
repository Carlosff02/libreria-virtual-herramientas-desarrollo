package com.literalura.biblo.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.literalura.biblo.dto.LibroDTO;
import com.literalura.biblo.models.ApiResponse;

public class ConvierteDatos implements IConvierteDatos{
    private ObjectMapper objectMapper = new ObjectMapper();


    @Override
    public <T> T obtenerDatos(String json, Class<T> clase) {
        try {
            // Deserializa el JSON en la clase ApiResponse, que contiene la lista de libros
            ApiResponse apiResponse = objectMapper.readValue(json, ApiResponse.class);
            System.out.println(apiResponse);
            // Verificar si la lista de resultados no está vacía
            if (apiResponse != null && apiResponse.getResults() != null && apiResponse.getResults().size()!=0) {
                // Obtener el primer libro
                LibroDTO libroDTO = apiResponse.getResults().get(0);  // Obtiene el primer libro de la lista
                //System.out.println("Primer libro: " + libroDTO);
                return (T) libroDTO;  // Devuelve el primer libro
            } else {

                return null;
            }
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error al deserializar JSON: " + e.getMessage(), e);
        }
    }

}
