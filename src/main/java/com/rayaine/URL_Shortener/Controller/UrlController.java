package com.rayaine.URL_Shortener.Controller;

import com.rayaine.URL_Shortener.Service.UrlService;
import com.rayaine.URL_Shortener.model.Url;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;

@RestController
public class UrlController {

    private final UrlService urlService;

    public UrlController(UrlService urlService){
        this.urlService = urlService;
    }


    @PostMapping("/api/shorten")
    public ResponseEntity<?> shortenUrl(@RequestBody Map<String,String> request ){
        Url url = urlService.shortenUrl(request.get("url"));
        Map<String,String> response = new HashMap<>();
        response.put("shortCode",url.getShortCode());
        response.put("shortUrl","http://localhost:8080/" + url.getShortCode());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @GetMapping("/{shortCode}")
    public ResponseEntity<?> redirect(@PathVariable String shortCode){
        Url url = urlService.incrementClicks(shortCode);
        return ResponseEntity.status(HttpStatus.FOUND).location(URI.create(url.getOriginalUrl())).build();
    }
    @GetMapping("/api/stats/{shortCode}")
    public ResponseEntity<?> getStats(@PathVariable String shortCode){
        return ResponseEntity.ok(urlService.getStats(shortCode));
    }
    @DeleteMapping("/api/url/{shortCode}")
    public ResponseEntity<?> deleteUrl(@PathVariable String shortCode){
        urlService.deleteUrl(shortCode);
        Map<String,String> response = new HashMap<>();
        response.put("message","Deleted successfully");
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
