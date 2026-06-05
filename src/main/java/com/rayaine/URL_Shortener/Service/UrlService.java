package com.rayaine.URL_Shortener.Service;

import com.rayaine.URL_Shortener.Repository.UrlRepository;
import com.rayaine.URL_Shortener.model.Url;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;
@Service
public class UrlService {

    private final Random random = new Random();
    private final String ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private final UrlRepository urlRepository;

    public UrlService(UrlRepository urlRepository) {
        this.urlRepository = urlRepository;
    }


    private String generateShortCode(){
        char[] chars = new char[6];
        for( int i = 0 ; i < 6 ; i++ ){
            chars[i] = ALPHABET.charAt(random.nextInt(ALPHABET.length()));
        }
        return new String(chars,0,6);
    }

    public Url shortenUrl(String originalUrl){
        Url url = new Url();
        url.setOriginalUrl(originalUrl);
        url.setShortCode(this.generateShortCode());
        url.setCreatedAt(LocalDateTime.now());
        url.setClicks(0);
        urlRepository.save(url);
        return url;
    }

    public Url getByShortCode(String shortCode) {
        Optional<Url> url = urlRepository.findByShortCode(shortCode);
        if( url.isEmpty() ) throw new RuntimeException("Short Url not found");
        else return url.get();
    }

    public Url getStats(String shortCode){
        return this.getByShortCode(shortCode);
    }

    public void deleteUrl(String shortCode){
        urlRepository.delete(this.getByShortCode(shortCode));
    }

    public Url incrementClicks(String shortCode){
        Url url = this.getByShortCode(shortCode);
        url.setClicks(url.getClicks()+1);
        return urlRepository.save(url);
    }
}
