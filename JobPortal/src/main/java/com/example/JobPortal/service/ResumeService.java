package com.example.JobPortal.service;

import org.apache.tika.Tika;
import org.apache.tika.exception.TikaException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class ResumeService {

    private final Tika tika = new Tika();

    public String extractKeywords(MultipartFile file, Long userId) throws TikaException {
        try {
            
            String text = tika.parseToString(file.getInputStream());

           
            String[] words = text.split("\\s+");

            
            return "Extracted " + words.length + " words from resume for user " + userId;
        } catch (IOException e) {
            throw new RuntimeException("Failed to parse resume", e);
        }
    }
}
