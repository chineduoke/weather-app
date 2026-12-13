package com.bptn.weatherapp.service;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.bptn.weatherapp.domain.FavouriteCityResponse;
import com.bptn.weatherapp.exception.domain.CityNotFoundException;
import com.bptn.weatherapp.exception.domain.FavouriteCityExistsException;
import com.bptn.weatherapp.exception.domain.FavouriteCityMaxReachedException;
import com.bptn.weatherapp.exception.domain.FavouriteCityNotFoundException;
import com.bptn.weatherapp.exception.domain.FavouriteCityNotUserException;
import com.bptn.weatherapp.exception.domain.UserNotFoundException;
import com.bptn.weatherapp.jpa.City;
import com.bptn.weatherapp.jpa.FavouriteCity;
import com.bptn.weatherapp.jpa.User;
import com.bptn.weatherapp.provider.ResourceProvider;
import com.bptn.weatherapp.repository.CityRepository;
import com.bptn.weatherapp.repository.FavouriteCityRepository;
import com.bptn.weatherapp.repository.UserRepository;

@Service
public class FavouriteCityService {

	@Autowired
	private FavouriteCityRepository favouriteCityRepository;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private CityRepository cityRepository;

	@Autowired
	private ResourceProvider resourceProvider;

	public void createFavouriteCity(Integer cityId) {

		String username = SecurityContextHolder.getContext().getAuthentication().getName();

		User user = userRepository.findByUsername(username)
				.orElseThrow(() -> new UserNotFoundException("User not found: " + username));

		City city = cityRepository.findById(cityId)
				.orElseThrow(() -> new CityNotFoundException("City not found: " + cityId));

		if (favouriteCityRepository.findByUserAndCity(user, city).isPresent()) {
			throw new FavouriteCityExistsException("Favourite city already exists for user: " + username);
		}

		long favouriteCityCount = favouriteCityRepository.countByUser(user);
		int maxFavouriteCities = resourceProvider.getMaxFavouriteCities();
		if (favouriteCityCount >= maxFavouriteCities) {
			throw new FavouriteCityMaxReachedException(
					"Maximum number of favourite cities reached for user: " + username);
		}

		FavouriteCity favouriteCity = new FavouriteCity();
		favouriteCity.setUser(user);
		favouriteCity.setCity(city);
		favouriteCity.setCreatedOn(Timestamp.from(Instant.now()));

		favouriteCityRepository.save(favouriteCity);
	}

	public FavouriteCityResponse getFavouriteCities() {
		String username = SecurityContextHolder.getContext().getAuthentication().getName();

		User user = userRepository.findByUsername(username)
				.orElseThrow(() -> new UserNotFoundException("User not found: " + username));

		List<FavouriteCity> favouriteCities = favouriteCityRepository.findByUser(user);
		int maxFavouriteCities = resourceProvider.getMaxFavouriteCities();

		return new FavouriteCityResponse(favouriteCities, maxFavouriteCities);
	}

	public void deleteFavouriteCity(Integer favouriteCityId) {
		String username = SecurityContextHolder.getContext().getAuthentication().getName();

		User user = userRepository.findByUsername(username)
				.orElseThrow(() -> new UserNotFoundException("User not found: " + username));

		FavouriteCity favouriteCity = favouriteCityRepository.findById(favouriteCityId)
				.orElseThrow(() -> new FavouriteCityNotFoundException("Favourite city not found: " + favouriteCityId));

		if (!favouriteCity.getUser().getUserId().equals(user.getUserId())) {
		    throw new FavouriteCityNotUserException("Favourite city does not belong to user: " + username);
		}

		favouriteCityRepository.delete(favouriteCity);
	}

}
