package com.rating.rating.impl;

import com.rating.rating.entities.Hotel;
import com.rating.rating.entities.Rating;
import com.rating.rating.repositories.RatingReposotory;
import com.rating.rating.service.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class RatingServiceImpl implements RatingService {
    @Autowired
    RatingReposotory ratingReposotory;
    @Autowired
    RestTemplate restTemplate;
    @Override
    public Rating saveRating(Rating rating) {
            String id= UUID.randomUUID().toString();
            rating.setRatingId(id);
        return ratingReposotory.save(rating);
    }

    @Override
    public Rating getHotel(String ratingId) {
        Optional optional= ratingReposotory.findById(ratingId);
        if(!optional.isEmpty())
            return (Rating)optional.get();
        return null;
    }

    @Override
    public List<Rating> getAllHotel() {
        return ratingReposotory.findAll();
    }

    @Override
    public List<Rating> getRatingByUserId(String userId) {

       List<Rating>rating=ratingReposotory.findByUserId(userId);
//        List<Rating> rating=ratingReposotory.findAllById(Collections.singleton(userId));

        rating.stream().map(rating1 ->{
            Hotel hotels = restTemplate.getForObject("http://localhost:9092/hotel/29b5f36c-078c-4ad3-acc8-89554cad0bce", Hotel.class);
            rating1.setHotel(hotels);
            return rating1;
        }).collect(Collectors.toList());

        return rating;


    }

    @Override
    public List<Rating> getRatingByHotelId(String hotelId) {
        return ratingReposotory.findAllById(Collections.singleton(hotelId));
    }
}
