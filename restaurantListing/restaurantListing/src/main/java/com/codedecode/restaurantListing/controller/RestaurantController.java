package com.codedecode.restaurantListing.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.codedecode.restaurantListing.dto.RestaurantDTO;
import com.codedecode.restaurantListing.service.RestaurantService;

@RestController
@RequestMapping("/restaurant")
public class RestaurantController {

	@Autowired
	RestaurantService restaurantService;

	@PostMapping("/addRestaurant")
	public ResponseEntity<?> saveRestaurant(@RequestBody RestaurantDTO restuarantDTO) {
		try {
			restuarantDTO = this.restaurantService.storeRestaurant(restuarantDTO);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return new ResponseEntity<>(restuarantDTO, HttpStatus.CREATED);
	}

	@GetMapping("/list")
	public ResponseEntity<List<RestaurantDTO>> fetchAllRestaurant() {
		return new ResponseEntity<List<RestaurantDTO>>(this.restaurantService.findAllRestaurant(), HttpStatus.OK);
	}

	@GetMapping("/findby/{id}")
	public ResponseEntity<?> findByIdRestaurant(@PathVariable("id") Long id) {
		RestaurantDTO dto = this.restaurantService.getByIdRestaurant(id);
		return new ResponseEntity<RestaurantDTO>(dto, HttpStatus.OK);

	}
}
