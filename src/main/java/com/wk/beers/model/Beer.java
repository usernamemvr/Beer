package com.wk.beers.model;

import lombok.Data;

import java.util.Map;

@Data
public class Beer {
    private String price;
    private String name;
    private Object rating;
    private String image;
    private int id;

    @Data
    public static class Rating {
        private double average;
        private int reviews;
    }


    public double getAverageRating() {
        if (rating instanceof Rating r) return r.getAverage();
        if (rating instanceof Map<?, ?> map) {
            Object avg = map.get("average");
            if (avg != null) return Double.parseDouble(avg.toString());
        }
        return 0.0; // keeping here to default if rating is invalid or "nice"
    }
}
