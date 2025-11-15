# Prerequisities
JDK 11
Docker

# How bring the mockservice up
cd mockserver  
docker compose up  
the mocke server will start at port 1080

# How bring the service up
./mvnw clean install -DskipTests  
java -jar target/simple-springboot-app-0.0.1-SNAPSHOT.jar  
The server will start at port 9001

# How to run the tests
./mvnw test  

# Cart Offer Assignment

## Overview
This project implements a cart offer feature for Zomato. It allows applying offers to cart based on customer segments.

## Implemented Test Cases
- TC01: FLATX offer for p1 segment
- TC02: FLATXPERCENT offer for p1 segment
- TC07: Multiple segments (p1, p2)
- TC09: Invalid segment (p4)
- TC11: Zero offer value
- TC13: High offer value (exceeds cart value)
- TC14: Empty segment list

## Bugs Found
- API accepts offers for invalid segments (e.g., p4). (TC09)
- API accepts offers for empty segment lists. (TC14)

## Notes
- The test case sheet is included in the project folder.
- JDK 17 was used for development and testing.
