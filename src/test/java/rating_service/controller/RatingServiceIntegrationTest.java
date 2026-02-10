package rating_service.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import rating_service.Model.Rating;
import rating_service.Model.RatingRequest;
import rating_service.repo.RatingRepository;
import tools.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
public class RatingServiceIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private RatingRepository ratingRepository;

    @BeforeEach
    public void setup() {
        ratingRepository.deleteAll(); // clear H2 DB before each test
    }

    @Test
    void givenRating_whenCreateRating_thenReturnSavedRating() throws Exception {
        RatingRequest ratingRequest = new RatingRequest();
        ratingRequest.setName("RRR");
        ratingRequest.setStars(4.5);

        mockMvc.perform(post("/ratings/save")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(ratingRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("RRR"))
                .andExpect(jsonPath("$.avgRating").value(4.5)) // fixed field name
                .andExpect(jsonPath("$.count").value(1));
    }

    @Test
    void shouldGetRatingById() throws Exception {
        Rating rating = new Rating();
        rating.setName("RRR");
        rating.setAvgRating(4.5);
        rating.setCount(1);

        Rating savedRating = ratingRepository.save(rating);

        mockMvc.perform(get("/ratings/{id}", savedRating.getName()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("RRR"))
                .andExpect(jsonPath("$.avgRating").value(4.5))
                .andExpect(jsonPath("$.count").value(1));
    }

    

//    @Test
//    void shouldUpdateRating() throws Exception {
//        Rating rating = new Rating();
//        rating.setName("RRR");
//        rating.setAvgRating(4.5);
//        rating.setCount(1);
//
//        Rating savedRating = ratingRepository.save(rating);
//
//        Rating updatedRating = new Rating();
//        updatedRating.setName("RRR Updated");
//        updatedRating.setAvgRating(4.8);
//        updatedRating.setCount(2);
//
//        mockMvc.perform(put("/ratings/{id}", savedRating.getId())
//                .contentType(MediaType.APPLICATION_JSON)
//                .content(objectMapper.writeValueAsString(updatedRating)))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.name").value("RRR Updated"))
//                .andExpect(jsonPath("$.avgRating").value(4.8))
//                .andExpect(jsonPath("$.count").value(2));
//    }
}
