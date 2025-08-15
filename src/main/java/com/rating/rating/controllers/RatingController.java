package com.rating.rating.controllers;

import com.rating.rating.entities.Rating;
import com.rating.rating.service.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rating")
public class RatingController {
    @Autowired
    RatingService ratingService;
    @GetMapping
    public List<Rating> getAllRating()
    {
        return ratingService.getAllHotel();
    }

    @PostMapping
    public Rating getRating(@RequestBody Rating rating){
        return ratingService.saveRating(rating);

    }
    @GetMapping("/ratingId/{ratingId}")
    public Rating getRating(@PathVariable("ratingId") String ratingId){
        return ratingService.getHotel(ratingId);
    }

    @GetMapping("/userId/{userId}")
    public List<Rating> getRatingByUserId(@PathVariable("userId") String userId){
        return ratingService.getRatingByUserId(userId);
    }

    @GetMapping("/hotelId/{hotelId}")
    public List<Rating> getRatingByHotelId(@PathVariable("hotelId")String hotelId)
    {
        return ratingService.getRatingByHotelId(hotelId);
    }

}
