package com.mmed.ai_translator.controller;

import com.mmed.ai_translator.dto.RestApiResponse;
import com.mmed.ai_translator.service.TranslationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/translations")
public class TranslationRestController {

    private final TranslationService service;

    public TranslationRestController(TranslationService service) {
        this.service = service;
    }

    @GetMapping(params ="tr")
    public ResponseEntity<?> getTranslation(@RequestParam("tr") String data) {
        String translated = service.getTranslation(data);
        return ResponseEntity.status(HttpStatus.OK).body(
                new RestApiResponse<>(true, "Translation to Moroccan Darija", translated)
        );
    }
}
