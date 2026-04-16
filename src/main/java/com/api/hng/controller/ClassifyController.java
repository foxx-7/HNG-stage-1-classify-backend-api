package com.api.hng.controller;

import com.api.hng.dto.SuccessEntity;
import com.api.hng.dto.SuccessResponse;
import com.api.hng.exception.BadRequestException;
import com.api.hng.service.ClassificationService;
import jakarta.validation.constraints.Pattern;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URISyntaxException;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Slf4j
public class ClassifyController {

    private final ClassificationService classificationService;

    @GetMapping("/classify")
    public ResponseEntity<@NonNull SuccessEntity> classifyUserProfile(@RequestParam  @Pattern(regexp = "^[a-zA-Z\\s]+$")String name){
        //@Pattern(regexp = "^[a-zA-Z\\s]+$")

        log.info("incoming request received for user: {}", name);

        try {
            return ResponseEntity.status(HttpStatus.OK).body(classificationService.classifyProfile(name));
        }catch(URISyntaxException e){
            log.error("uri syntax error: {} at com.api.hng.controller.ClassifyControl", e.getMessage(), e.getCause());
            throw new BadRequestException("bad url syntax");
        }
    }
}
