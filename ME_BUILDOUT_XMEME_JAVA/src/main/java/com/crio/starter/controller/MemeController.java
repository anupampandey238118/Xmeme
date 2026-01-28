package com.crio.starter.controller;

import lombok.RequiredArgsConstructor;
import java.util.*;
import com.crio.starter.DTO.MemeResponse;
import com.crio.starter.data.Meme;
import com.crio.starter.service.DuplicateMemeException;
import com.crio.starter.service.MemeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class MemeController {

    private final MemeService memeService;

    @PostMapping("/memes")
    public ResponseEntity<?> createMeme(@RequestBody Meme meme) {
        try {
            Meme saved = memeService.createMeme(meme);
            // Map<String, Object> response = new HashMap<>();
            // response.put("id", saved.getId());
            return ResponseEntity.status(HttpStatus.CREATED).body(new MemeResponse(saved.getId()));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        } catch (DuplicateMemeException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }

    // @GetMapping("/memes")
    // public List<Meme> getMemes() {
    //     return memeService.getLatest100Memes();
    // }

    @GetMapping("/memes/{id}")
    public ResponseEntity<Meme> getMemeById(@PathVariable Long id) {
        return memeService.getMemeById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/memes")
    public ResponseEntity<List<Meme>> getMemes() {
        return ResponseEntity.ok(memeService.getLatest100Memes());
}

}
