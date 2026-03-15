package com.hoanglinh.spring_boot_template.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hoanglinh.spring_boot_template.dto.DictionaryApiResponse;
import com.hoanglinh.spring_boot_template.exceptions.DictionaryApiFetchException;
import com.hoanglinh.spring_boot_template.exceptions.DictionaryWordNotFoundException;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DictionaryApiService {

    private final ObjectMapper objectMapper;
    private final CloseableHttpClient httpClient;
    private final String baseUrl;

    public DictionaryApiService(ObjectMapper objectMapper,
            CloseableHttpClient httpClient,
            @Value("${dictionary.api.base-url:https://api.dictionaryapi.dev/api/v2/entries/en}") String baseUrl) {
        this.objectMapper = objectMapper;
        this.httpClient = httpClient;
        this.baseUrl = baseUrl;
    }

    public DictionaryApiResponse fetchWordDetails(String word) {
        HttpGet request = new HttpGet(baseUrl + "/" + word);

        try {
            return httpClient.execute(request, response -> {
                if (response.getCode() == 404) {
                    throw new DictionaryWordNotFoundException(word);
                }

                if (response.getCode() >= 200 && response.getCode() < 300) {
                    String jsonResponse = EntityUtils.toString(response.getEntity());
                    List<DictionaryApiResponse> apiResponses = objectMapper.readValue(
                            jsonResponse,
                            new TypeReference<List<DictionaryApiResponse>>() {
                            });

                    if (apiResponses != null && !apiResponses.isEmpty()) {
                        return apiResponses.getFirst();
                    }
                }

                throw new DictionaryApiFetchException(
                        "Failed to fetch word details. HTTP Status: " + response.getCode(),
                        HttpStatus.INTERNAL_SERVER_ERROR);
            });
        } catch (DictionaryWordNotFoundException | DictionaryApiFetchException e) {
            throw e;
        } catch (Exception e) {
            throw new DictionaryApiFetchException("Failed to fetch word details: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
