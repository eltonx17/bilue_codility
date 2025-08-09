package com.test;

import org.springframework.http.*;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import java.time.ZonedDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
public class HealthcheckController {

    // Your solution

    @GetMapping(value = "/healthcheck", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Map<String, String>> healthcheck(@RequestParam(value = "format", required = false) String format) {
        if(format == null || !(format.equals("short") || format.equals("full"))) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        Map<String, String> response = new HashMap<>();
        response.put("status", "OK");

        if(format.equals("full")) response.put("currentTime", ZonedDateTime.now().toString());

        return ResponseEntity.ok(response);
    }

    @PutMapping(value = "/healthcheck", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> healthcheckPut() {
        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).build();
    }

    @PostMapping(value = "/healthcheck", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> healthcheckPost() {
        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).build();
    }


    @DeleteMapping(value = "/healthcheck", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> healthcheckDelete() {
        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).build();
    }

}
