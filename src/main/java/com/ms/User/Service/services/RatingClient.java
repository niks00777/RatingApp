package com.ms.User.Service.services;

import com.ms.User.Service.entities.Rating;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "RATING-SERVICE")
public interface RatingClient {

    @GetMapping("rating/getallratings")
    List<Rating> getAllratings();

    @GetMapping("rating/getratingsbyuserid/{userId}")
    ResponseEntity<List<Rating>> getRatingByUserId(@PathVariable String userId);


}
