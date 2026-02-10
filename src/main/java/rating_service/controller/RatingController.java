package rating_service.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;
import rating_service.Model.Rating;
import rating_service.Model.RatingRequest;
import rating_service.ratingservice.RatingService;

@RestController
@RequestMapping("/ratings")
@Slf4j
public class RatingController {
	
	@Autowired
	RatingService ratingService;
	
	@GetMapping("/{name}")
	public ResponseEntity<Rating> fetchRating(@PathVariable String name)
	{
		Rating rating=ratingService.fetchRating(name);
		log.info("Movie data fetched successfully");
		return ResponseEntity.ok(rating);
		
	}
	
	@PostMapping("/save")
	public ResponseEntity<Rating> updateRating(@RequestBody RatingRequest rating)
	{
		Rating newAvgRating=ratingService.updateRating(rating.getName(), rating.getStars());
		log.info("Movie data updated successfully");
		return ResponseEntity.ok(newAvgRating);
	}

}
