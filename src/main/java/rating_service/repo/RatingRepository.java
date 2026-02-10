package rating_service.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import rating_service.Model.Rating;

@Repository
public interface RatingRepository extends JpaRepository<Rating, Long> {

    Rating findByName(String name);

    List<Rating> findAllByAvgRatingBetween(Double min, Double max);
}


