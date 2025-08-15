package com.rating.rating.service;

import com.rating.rating.entities.Rating;

import java.util.List;

public interface RatingService {
    public Rating saveRating(Rating rating);
    public Rating getHotel(String ratingId);
    public List<Rating> getAllHotel();

    public List<Rating> getRatingByUserId(String userId);

    public List<Rating> getRatingByHotelId(String hotelId);

}
