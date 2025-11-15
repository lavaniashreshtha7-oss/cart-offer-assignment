package com.springboot;

import com.springboot.controller.OfferRequest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class CartOfferApplicationTests {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    public void checkFlatXForOneSegment() throws Exception {
        List<String> segments = new ArrayList<>();
        segments.add("p1");
        OfferRequest offerRequest = new OfferRequest(1, "FLATX", 10, segments);
        boolean result = addOffer(offerRequest);
        Assertions.assertEquals(result, true); // able to add offer
    }

    public boolean addOffer(OfferRequest offerRequest) {
        ResponseEntity<String> response = restTemplate.postForEntity(
                "/api/v1/offer",
                offerRequest,
                String.class
        );
        System.out.println("POST Response Code :: " + response.getStatusCode());
        System.out.println(response.getBody());
        return response.getStatusCode() == HttpStatus.OK;
    }

    @Test
public void checkFlatXForP1Segment() throws Exception {
    List<String> segments = new ArrayList<>();
    segments.add("p1");
    OfferRequest offerRequest = new OfferRequest(1, "FLATX", 10, segments);
    boolean result = addOffer(offerRequest);
    Assertions.assertEquals(result, true);
}

@Test
public void checkFlatXPercentForP1Segment() throws Exception {
    List<String> segments = new ArrayList<>();
    segments.add("p1");
    OfferRequest offerRequest = new OfferRequest(1, "FLATXPERCENT", 10, segments);
    boolean result = addOffer(offerRequest);
    Assertions.assertEquals(result, true);
}

@Test
public void checkFlatXForMultipleSegments() throws Exception {
    List<String> segments = new ArrayList<>();
    segments.add("p1");
    segments.add("p2");
    OfferRequest offerRequest = new OfferRequest(1, "FLATX", 10, segments);
    boolean result = addOffer(offerRequest);
    Assertions.assertEquals(result, true);
}

@Test
public void checkFlatXForInvalidSegment() throws Exception {
    List<String> segments = new ArrayList<>();
    segments.add("p4");
    OfferRequest offerRequest = new OfferRequest(1, "FLATX", 10, segments);
    boolean result = addOffer(offerRequest);
    Assertions.assertEquals(result, false); // Offer should not be applied for invalid segment. 
    //Note: Test fails because API currently accepts offers for invalid segments (bug).
    
}

@Test
public void checkFlatXWithZeroValue() throws Exception {
    List<String> segments = new ArrayList<>();
    segments.add("p1");
    OfferRequest offerRequest = new OfferRequest(1, "FLATX", 0, segments);
    boolean result = addOffer(offerRequest);
    Assertions.assertEquals(result, true); // Offer should be applied
}

@Test
public void checkFlatXWithHighValue() throws Exception {
    List<String> segments = new ArrayList<>();
    segments.add("p1");
    OfferRequest offerRequest = new OfferRequest(1, "FLATX", 300, segments);
    boolean result = addOffer(offerRequest);
    Assertions.assertEquals(result, true); // Offer should be applied
}

@Test
public void checkFlatXWithEmptySegmentList() throws Exception {
    List<String> segments = new ArrayList<>();
    OfferRequest offerRequest = new OfferRequest(1, "FLATX", 10, segments);
    boolean result = addOffer(offerRequest);
    Assertions.assertEquals(result, false); // Offer should not be applied for empty segment list.
    // Note: Test fails because API currently accepts offers for empty segment list (bug)
}

}





