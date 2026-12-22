package uk.ac.westminster.products_api.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InfoController {

    @Operation(summary = "gives information about the api")
    @GetMapping("/info")
    public String getInfo(){
        return "This application is a products-api application which I have done in my university tutorial";
    }
}
