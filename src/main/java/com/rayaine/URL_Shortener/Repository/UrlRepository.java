package com.rayaine.URL_Shortener.Repository;

import com.rayaine.URL_Shortener.model.Url;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UrlRepository extends JpaRepository<Url,Long>{
    Optional<Url> findByShortCode(String shortCode );
}
