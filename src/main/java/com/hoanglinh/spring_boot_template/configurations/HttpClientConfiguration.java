package com.hoanglinh.spring_boot_template.configurations;

import org.apache.hc.client5.http.config.RequestConfig;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.client5.http.impl.io.PoolingHttpClientConnectionManager;
import org.apache.hc.client5.http.impl.io.PoolingHttpClientConnectionManagerBuilder;
import org.apache.hc.core5.util.Timeout;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

@Configuration
public class HttpClientConfiguration {

    @Bean
    public PoolingHttpClientConnectionManager poolingConnectionManager(
            @Value("${http.client.max-conn-total:100}") int maxConnTotal,
            @Value("${http.client.max-conn-per-route:20}") int maxConnPerRoute) {
        return PoolingHttpClientConnectionManagerBuilder.create()
                .setMaxConnTotal(maxConnTotal)
                .setMaxConnPerRoute(maxConnPerRoute)
                .build();
    }

    @Bean
    public RequestConfig requestConfig(
            @Value("${http.client.connection-request-timeout:5}") int connectionRequestTimeout,
            @Value("${http.client.response-timeout:30}") int responseTimeout) {
        return RequestConfig.custom()
                .setConnectionRequestTimeout(Timeout.ofSeconds(connectionRequestTimeout))
                .setResponseTimeout(Timeout.ofSeconds(responseTimeout))
                .build();
    }

    @Bean
    public CloseableHttpClient httpClient(
            PoolingHttpClientConnectionManager poolingConnectionManager,
            RequestConfig requestConfig) {
        
        return HttpClients.custom()
                .setConnectionManager(poolingConnectionManager)
                .setDefaultRequestConfig(requestConfig)
                .build();
    }

    @Bean
    public RestClient.Builder restClientBuilder(CloseableHttpClient httpClient) {
        HttpComponentsClientHttpRequestFactory factory = new HttpComponentsClientHttpRequestFactory(httpClient);
        return RestClient.builder().requestFactory(factory);
    }
}
