package com.springboot.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.bind.annotation.*;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class AutowiredController {

    List<OfferRequest> allOffers = new ArrayList<>();

    @PostMapping(path = "/api/v1/offer")
    public ApiResponse postOperation(@RequestBody OfferRequest offerRequest) {
        System.out.println(offerRequest);
        allOffers.add(offerRequest);
        return new ApiResponse("success");
    }

    @PostMapping(path = "/api/v1/cart/apply_offer")
    public ApplyOfferResponse applyOffer(@RequestBody ApplyOfferRequest applyOfferRequest) throws Exception {

        int cartVal = applyOfferRequest.getCartValue();

        SegmentResponse segmentResponse = getSegmentResponse(applyOfferRequest.getUserId());

        Optional<OfferRequest> matchRequest =
                allOffers.stream()
                        .filter(x -> x.getRestaurantId() == applyOfferRequest.getRestaurantId())
                        .filter(x -> x.getCustomerSegment().contains(segmentResponse.getSegment()))
                        .findFirst();

        if (matchRequest.isPresent()) {
            OfferRequest offer = matchRequest.get();

            if ("FLATX".equals(offer.getOfferType())) {
                cartVal = cartVal - offer.getOfferValue();
            } else {
                cartVal = (int) (cartVal - cartVal * (offer.getOfferValue() * 0.01));
            }
        }

        return new ApplyOfferResponse(cartVal);
    }

    private SegmentResponse getSegmentResponse(int userid) {
        SegmentResponse response = new SegmentResponse();
        try {
            String urlString = "http://localhost:1080/api/v1/user_segment?user_id=" + userid;
            URL url = new URL(urlString);

            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestProperty("accept", "application/json");

            InputStream responseStream = connection.getInputStream();

            ObjectMapper mapper = new ObjectMapper();
            response = mapper.readValue(responseStream, SegmentResponse.class);

        } catch (Exception e) {
            System.out.println(e);
        }

        return response;
    }
}
