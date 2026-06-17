/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.eti.ana.RestClient.cepService;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient;

/**
 *
 * @author Aluno
 */
@Configuration
public class CepHttpClientConfig {
    @Value ("${servicos.viacep.base-url}")
    private String cepApiBaseUrl;
   @Bean
public RestClient restClient() {
    return RestClient.builder()
            .baseUrl(cepApiBaseUrl)
            .defaultHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
            .build();
}
}
