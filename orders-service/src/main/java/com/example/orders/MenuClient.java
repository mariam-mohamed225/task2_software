package com.example.orders;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import java.util.Optional;

@Component
public class MenuClient {
    private final RestClient restClient;

    public MenuClient(@Value("${restaurant.url}") String restaurantUrl) {
        this.restClient = RestClient.create(restaurantUrl);
    }

    public Optional<Double> findPrice(String item) {
        try {
            return Optional.ofNullable(restClient.get()
                    .uri("/menu/price?item={item}", item)
                    .retrieve()
                    .body(Double.class));
        } catch (HttpClientErrorException.NotFound e) {
            return Optional.empty();
        }
    }
}
