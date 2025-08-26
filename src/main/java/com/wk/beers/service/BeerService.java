package com.wk.beers.service;

import com.wk.beers.model.Beer;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BeerService {
    private static final String API_URL = "https://api.sampleapis.com/beers/ale";

    private final RestTemplate restTemplate = new RestTemplate();

    public List<Beer> fetchBeers() {
        Beer[] beers = restTemplate.getForObject(API_URL, Beer[].class);
        return Arrays.asList(beers);
    }

    public List<Beer> sortBeersByPrice(boolean ascending) {
        List<Beer> beers = fetchBeers();

        Comparator<Beer> comparator = Comparator.comparingDouble(b -> {
            try {
                String priceStr = b.getPrice();
                if (priceStr == null) return Double.MAX_VALUE; // for missing price i am keeping them at end
                priceStr = priceStr.replace("$", "").trim();
                priceStr = priceStr.replace("€", "").trim();
                return Double.parseDouble(priceStr);
            } catch (Exception e) {
                return Double.MAX_VALUE; // invalid price -> end examples = "price": "{{price}}", and "price": "{{&randomprice}}",
            }
        });

        if (!ascending) {
            comparator = comparator.reversed();
        }

        return beers.stream()
                .sorted(comparator)
                .collect(Collectors.toList());
    }

    public List<Beer> filterByAverage(double threshold) {
        return fetchBeers().stream()
                .filter(b -> b.getAverageRating() > threshold)
                .collect(Collectors.toList());
    }

}