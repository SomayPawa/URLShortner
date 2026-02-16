package com.example.url.project.service;

import com.example.url.project.dto.UrlRequest;
import com.example.url.project.dto.UrlResponse;
import com.example.url.project.model.Url;
import com.example.url.project.repository.UrlRepository;
import com.example.url.project.util.Base62Encoder;
import org.apache.kafka.common.protocol.types.Field;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.concurrent.TimeUnit;

@Service
public class UrlServiceImp implements UrlService {
    private static final String BASE_URL = "https://somay/";
    private static final String PREFIX = "shortUrl:";

    private final UrlRepository urlRepository;
    private final Base62Encoder base62Encoder;
    private final RedisTemplate<String,String> redisTemplate;

    public UrlServiceImp(UrlRepository urlRepository, Base62Encoder base62Encoder, RedisTemplate<String, String> redisTemplate) {
        this.urlRepository = urlRepository;
        this.base62Encoder = base62Encoder;
        this.redisTemplate = redisTemplate;
    }


    @Override
    public UrlResponse shortenUrl(UrlRequest request) {
        Url checkOriginalUrl = urlRepository.findByOriginalUrl(request.getOriginalUrl()).orElse(null);
        if(checkOriginalUrl != null){
            return buildResponse(checkOriginalUrl);
        }

        Url url = new Url();
        url.setOriginalUrl(request.getOriginalUrl());
        url.setCreatedAt(LocalDateTime.now());
        url.setClickCount(0L);

        Url savedUrl = urlRepository.save(url);

        String shortcd = base62Encoder.ShortCodeById(savedUrl.getId());

        savedUrl.setShortCode(shortcd);
        urlRepository.save(savedUrl);

        return buildResponse(savedUrl);

    }

    @Override
    public String getOriginalUrl(String shortCode) { //based on short code it will redirect to original url

        String cacheUrl = redisTemplate.opsForValue().get(PREFIX+shortCode);

        if(cacheUrl != null){
            System.out.println("Fetched From Redis");
            return cacheUrl;
        }

        Url url = urlRepository.findByShortCode(shortCode)
                 .orElseThrow(()->new RuntimeException("Short URL not found"));

        redisTemplate.opsForValue().set(PREFIX+shortCode,url.getOriginalUrl(),50, TimeUnit.MINUTES);

        System.out.println("Fetched from DB and store in Redis");

        url.setClickCount(url.getClickCount()+1);
        urlRepository.save(url);

        return url.getOriginalUrl();
    }

    private UrlResponse buildResponse(Url url) {
        UrlResponse response = new UrlResponse();
        response.setOriginalUrl(url.getOriginalUrl());
        response.setShortCode(url.getShortCode());
        response.setShortUrl(BASE_URL + url.getShortCode());
        return response;
    }

}
