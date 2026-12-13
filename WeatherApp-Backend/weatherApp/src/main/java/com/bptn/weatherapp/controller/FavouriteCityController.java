package com.bptn.weatherapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bptn.weatherapp.domain.FavouriteCityResponse;
import com.bptn.weatherapp.service.FavouriteCityService;

@CrossOrigin
@RestController
@RequestMapping("/favouriteCities")
public class FavouriteCityController {
	@Autowired
	private FavouriteCityService favouriteCityService;

	@PostMapping("/{cityId}")
	public void createFavouriteCity(@PathVariable int cityId) {
		favouriteCityService.createFavouriteCity(cityId);
	}

	@GetMapping
	public FavouriteCityResponse getFavouriteCities() {
		return favouriteCityService.getFavouriteCities();
	}

	@DeleteMapping("/{favouriteCityId}")
	public void deleteFavouriteCity(@PathVariable int favouriteCityId) {
		favouriteCityService.deleteFavouriteCity(favouriteCityId);
	}
}
