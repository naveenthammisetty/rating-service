package rating_service.ratingservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import rating_service.Exception.NotFoundException;
import rating_service.Model.Rating;
import rating_service.repo.RatingRepository;

@Service
public class RatingService {
	
	@Autowired
	RatingRepository ratingRepository;
	
	public Rating updateRating(String name, double passedRating)
	{
		Rating rating=ratingRepository.findByName(name);
		if(rating==null)
		{
			rating =new Rating();
			rating.setCount(1);
			rating.setName(name);
			rating.setAvgRating(passedRating);
		}
		else
		{
		int count=rating.getCount();
		
		double newAverage=(rating.getAvgRating() * count + passedRating)/ (count+1);
		
		rating.setAvgRating(newAverage);
		rating.setCount(count+1);
		}
		
		return ratingRepository.save(rating);
		
		 
	
	}
	
	public Rating fetchRating(String name)
	{
		Rating rating=ratingRepository.findByName(name);
		if(rating==null)
		{
		
			throw new NotFoundException("Movie not found:"+ name);
			
		}
		
		return rating;
		
	}
	

}
