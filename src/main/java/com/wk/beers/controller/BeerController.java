package com.wk.beers.controller;

import com.wk.beers.model.Beer;
import com.wk.beers.service.BeerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/beers")
public class BeerController {

    private final BeerService beerService;

    public BeerController(BeerService beerService) {
        this.beerService = beerService;
    }

    //sorting here between ascending and descending based on boolean by default the value is true
    @GetMapping("/sort")
    public List<Beer> sortBeers(@RequestParam(defaultValue = "true") boolean ascending) {
        return beerService.sortBeersByPrice(ascending);
    }

    //Only rating based on "4.5" (for now hardcoded the value can change it later)are added here
    @GetMapping("/filter")
    public List<Beer> filterBeers(@RequestParam(defaultValue = "4.5") double threshold) {
        return beerService.filterByAverage(threshold);
    }
}
