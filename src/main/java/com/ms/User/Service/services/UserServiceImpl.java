package com.ms.User.Service.services;

import com.ms.User.Service.entities.Hotel;
import com.ms.User.Service.entities.Rating;
import com.ms.User.Service.entities.User;
import com.ms.User.Service.exceptions.ResourceNotFoundException;
import com.ms.User.Service.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    RestTemplate restTemplate;

    @Autowired
    RatingClient ratingClient;

    @Override
    public User saveUser(User user) {
        String randomUserId= UUID.randomUUID().toString();
        user.setUserId(randomUserId);
        return userRepository.save(user);
    }

    @Override
    public User getUserByUserid(String userId) {

        CompletableFuture<User> userFuture=CompletableFuture.supplyAsync(()->{
            return userRepository.findById(userId).orElseThrow(
                    ()-> new ResourceNotFoundException("Resource not found with given ID:"+userId));});



        //User user=userRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("Resource not found with given ID:"+userId));

        CompletableFuture<Rating[]> ratingFuture=CompletableFuture.supplyAsync(()->{return restTemplate.getForObject("http://RATING-SERVICE/rating/getratingsbyuserid/"+userId,Rating[].class);});
       // Rating[] ratings=restTemplate.getForObject("http://RATING-SERVICE/rating/getratingsbyuserid/"+userId,Rating[].class);

        //Rating[] ratings= ratingClient.getRatingByUserId(userId);
        List<Rating> ratingListForUserId= Arrays.asList(ratingFuture.join());
         ratingListForUserId.stream().map(rating ->
                (restTemplate.getForEntity("http://localhost:8082/hotels/gethotelbyid/"+rating.getHotelId(), Hotel.class).getBody()));

        ratingListForUserId.forEach(rating-> rating.setHotel(restTemplate.getForObject("http://HOTEL-SERVICE/hotels/gethotelbyid/"+rating.getHotelId(), Hotel.class)));
       User user= userFuture.join();
       user.setRatings(ratingListForUserId);
        return user;
    }

    @Override
    public List<User> getAllUsers() {
        List<User> userList=userRepository.findAll();
        List<User> userWithRating=userList.stream().map(user -> {
            Rating[] ratings=restTemplate.getForObject("http://RATING-SERVICE/rating/getratingsbyuserid/"+user.getUserId(),Rating[].class);

            List<Rating> ratingListForUserId= Arrays.asList(ratings);
         /*ratingListForUserId.stream().map(rating ->
                (restTemplate.getForEntity("http://localhost:8082/hotels/gethotelbyid/"+rating.getHotelId(), Hotel.class).getBody()));
         */
            ratingListForUserId.forEach(rating-> rating.setHotel(CompletableFuture.supplyAsync(()->restTemplate.getForObject("http://HOTEL-SERVICE/hotels/gethotelbyid/"+rating.getHotelId(), Hotel.class)).join()));
            user.setRatings(ratingListForUserId);
            return user;
        }).collect(Collectors.toList());
        return userWithRating;
    }

    public User getUserByEmail(String email){
       // User user=userRepository.findByEmail(email);

        User user=new User();
        return user;
    }
}
