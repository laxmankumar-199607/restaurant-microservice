package com.codedecode.restaurantListing.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codedecode.restaurantListing.dto.RestaurantDTO;
import com.codedecode.restaurantListing.entity.Restaurant;
import com.codedecode.restaurantListing.mapper.RestaurantMapper;
import com.codedecode.restaurantListing.repository.RestaurantRepo;

@Service
public class RestaurantService {

	@Autowired(required = true)
	RestaurantMapper restaurantMapper;

	@Autowired
	RestaurantRepo restaurantRepo;

	public List<RestaurantDTO> findAllRestaurant() {

		List<Restaurant> listOfRestaurant = this.restaurantRepo.findAll();

//		List<RestuarantDTO> listOfRestaurantDTO = listOfRestaurant.stream()
//				.map(restaurant -> RestaurantMapper.INSTANCE.mapRestuarantToRestaurantDTO(restaurant))
//				.collect(Collectors.toList());

		return this.restaurantMapper.mapRestuarantToRestaurantDTO(listOfRestaurant);

	}

	public RestaurantDTO storeRestaurant(RestaurantDTO restuarantDTO) {
		Restaurant restaurant = null;
		try {
			restaurant = this.restaurantMapper.dtoToRestaurantEntity(restuarantDTO);
			restaurant = this.restaurantRepo.save(restaurant);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return restaurantMapper.entityToRestaurantDTO(restaurant);
	}

	public RestaurantDTO getByIdRestaurant(Long id) {
		try {
			Restaurant restaurant = this.restaurantRepo.findById(id).orElse(null);
			this.restaurantMapper.entityToRestaurantDTO(restaurant);

			return this.restaurantMapper.entityToRestaurantDTO(restaurant);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
}
