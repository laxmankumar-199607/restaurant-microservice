package com.codedecode.restaurantListing.mapper;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.codedecode.restaurantListing.dto.RestaurantDTO;
import com.codedecode.restaurantListing.entity.Restaurant;

@Component
public class RestaurantMapper {
	

//	RestaurantMapper INSTANCE = Mappers.getMapper(RestaurantMapper.class);
	
	 List<Restaurant> mapRestuarantDTOToRestaurant(List<RestaurantDTO> dto) {
		return dto.stream()
				.filter(Objects :: nonNull)
				.map(this :: dtoToRestaurantEntity)
				.collect(Collectors.toList());
	}
	
	 public List<RestaurantDTO> mapRestuarantToRestaurantDTO(List<Restaurant> restaurantList) {
	return restaurantList.stream()
			.filter(Objects :: nonNull)
			.map(this :: entityToRestaurantDTO)
			.collect(Collectors.toList());
	}
	
	public  Restaurant dtoToRestaurantEntity(RestaurantDTO restuarantDTO) {
		Restaurant restaurant = new Restaurant();
	
		restaurant.setAddress(restuarantDTO.getAddress());
		restaurant.setCity(restuarantDTO.getCity());
//		restaurant.setId(restuarantDTO.getId());
		restaurant.setName(restuarantDTO.getName());
		restaurant.setRestaurantDescription(restuarantDTO.getRestaurantDescription());
		
		return restaurant;
	}
	
	public  RestaurantDTO entityToRestaurantDTO(Restaurant restuarant) {
		RestaurantDTO restaurantDTO = new RestaurantDTO();
	
		restaurantDTO.setAddress(restuarant.getAddress());
		restaurantDTO.setCity(restuarant.getCity());
		restaurantDTO.setId(restuarant.getId());
		restaurantDTO.setName(restuarant.getName());
		restaurantDTO.setRestaurantDescription(restuarant.getRestaurantDescription());
		
		return restaurantDTO;
	}
}
