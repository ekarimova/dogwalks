package com.ek.animal_walks.controller;

import com.ek.animal_walks.dto.WalkSummaryResponse;
import com.ek.animal_walks.service.AnimalWalksService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "walks", description = "Dog walks API")
@RestController
@RequestMapping("/api/walks")
public class WalksController {

    @Autowired
    private AnimalWalksService animalWalksService;

    @Operation(
            summary = "Get all dog walks",
            description = "Returns a list of all walks with the dog name, date, duration in minutes, weather description, and temperature."
    )
    @ApiResponse(
            responseCode = "200",
            description = "List of walks",
            content = @Content(
                    mediaType = "application/json",
                    array = @ArraySchema(schema = @Schema(implementation = WalkSummaryResponse.class))
            )
    )
    @GetMapping
    public ResponseEntity<List<WalkSummaryResponse>> getAllWalks() {
        return ResponseEntity.ok(animalWalksService.getWalkSummaries());
    }
}