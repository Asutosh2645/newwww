package com.propertyService.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.propertyService.dto.APIResponse;
import com.propertyService.dto.PropertyDto;
import com.propertyService.service.PropertyService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/property")
public class PropertyController {

    private final PropertyService propertyService;

    public PropertyController(PropertyService propertyService) {
        this.propertyService = propertyService;
    }

    @PostMapping(value = "/add-property",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<APIResponse> addProperty(
            @RequestParam("property") String propertyJson,
            @RequestParam("files") MultipartFile[] files) {

        try {
            ObjectMapper obj = new ObjectMapper();
            PropertyDto dto = obj.readValue(propertyJson, PropertyDto.class);

            PropertyDto propertyDto = propertyService.addProperty(dto, files);

            APIResponse apiResponse = new APIResponse();
            apiResponse.setData(propertyDto);
            apiResponse.setStatus(201);
            apiResponse.setMessage("Property Added Successfully!");

            return new ResponseEntity<>(apiResponse, HttpStatus.CREATED);

        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/get-property")
    public String getHello(){

        return "got the property";
    }
}