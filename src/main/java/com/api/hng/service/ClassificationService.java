package com.api.hng.service;

import com.api.hng.dto.ProfileData;
import com.api.hng.dto.SuccessResponse;
import com.api.hng.exception.*;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class ClassificationService {

    @Qualifier("restTemplate")
    private final RestTemplate restTemplate;

    @Value("${app.config.client-service-url}")
    private String genderizeApiUrl;

    //fetch and process upstream profile data
    public SuccessResponse classifyProfile(String profileName) throws URISyntaxException{

        //return bad-request http response if the required name parameter is missing
        if (profileName==null || profileName.isBlank()){
            log.error("blank profile name provided: {}",LocalDateTime.now());
            throw new BadRequestException("profile name is blank or null");
        }

        log.info("processing request for user: {}", profileName);

        final ResponseEntity<@NonNull ProfileData> response=fetchProfileData(profileName);

        final ProfileData responseBody= Optional.ofNullable(response.getBody())
                        .orElseThrow(()-> new MissingContentException("missing response body"));

        log.info("processing data: {}", responseBody);
       log.info("upstream server responded with status code: {}", response.getStatusCode());

        return switch (response.getStatusCode().value()) {
            case 200 -> processProfile(response.getBody());
            case 404 -> throw new NotFoundException("resource not found");
            case 500 -> throw new UpstreamServerFailureException("resource server failure at: "+genderizeApiUrl);
            case 502 -> throw new BadRequestException("upstream server at: "+genderizeApiUrl);
            case 400 -> throw new BadRequestException("missing name parameter");
            case 422 -> throw new UnprocessableEntityException("entity 'name' provided is not a string");
            default ->  throw new UpstreamServerFailureException("server could not process request");
        };
    }

    //upstream data processor
    private SuccessResponse processProfile(ProfileData profileData){

        log.info("data for user: {} processed successfully",profileData.getName());

        return SuccessResponse.builder()
                .name(profileData.getName())
                .gender(profileData.getGender())
                .sampleSize(profileData.getCount())
                .probability(profileData.getProbability())
                .isConfident(determineConfidence(profileData.getCount(), profileData.getProbability()))
                .processedAt(LocalDateTime.now())
                .build();
    }

    private ResponseEntity<@NonNull ProfileData> fetchProfileData(String name) throws URISyntaxException {
        final URI requestUrl= new URI(genderizeApiUrl+"/?name="
                +java.net.URLEncoder.encode(name, StandardCharsets.UTF_8));

        return restTemplate.getForEntity(requestUrl, ProfileData.class);

    }
    //function to determine if the user is confident;
    private boolean determineConfidence(long count, float probability) {
        return count>=100 && probability>=0.7;
    }
}
