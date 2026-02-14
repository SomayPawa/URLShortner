package com.example.url.project.service;

import com.example.url.project.dto.UrlRequest;
import com.example.url.project.dto.UrlResponse;

public interface UrlService {
    UrlResponse shortenUrl(UrlRequest request);
    String getOriginalUrl(String shortCode); // replace with original url
}
