package com.example.autocomplete.controller;

import com.example.autocomplete.dto.AutocompleteRequest;
import com.example.autocomplete.dto.UpdateWordRequest;
import com.example.autocomplete.service.AutocompleteService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/autocomplete")
public class AutocompleteController {
    private final AutocompleteService autocompleteService;

    public AutocompleteController(AutocompleteService autocompleteService) {
        this.autocompleteService = autocompleteService;
    }

    @GetMapping
    public ResponseEntity<List<String>> getSuggestions(@RequestParam String prefix, @RequestParam(defaultValue = "5") int k) {
        List<String> suggestions = autocompleteService.getSuggestions(prefix, k);
        return ResponseEntity.ok(suggestions);
    }

    @PostMapping
    public ResponseEntity<String> updateWord(@RequestBody UpdateWordRequest request) {
        autocompleteService.insertOrUpdate(request.getWord());
        return ResponseEntity.ok("Word updated: " + request.getWord());
    }
}
