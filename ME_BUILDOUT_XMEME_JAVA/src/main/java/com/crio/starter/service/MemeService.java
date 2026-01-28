package com.crio.starter.service;

import lombok.RequiredArgsConstructor;
import java.util.*;
import com.crio.starter.data.Meme;
import com.crio.starter.repository.MemeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;


@Service
// @RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class MemeService {

    private final MemeRepository memeRepository;

    @Autowired
    public MemeService(MemeRepository memeRepository) {
        this.memeRepository = memeRepository;
    }

    public Meme createMeme(Meme meme) {
        if (meme.getName() == null || meme.getName().trim().isEmpty()
                || meme.getCaption() == null || meme.getCaption().trim().isEmpty()
                || meme.getUrl() == null || meme.getUrl().trim().isEmpty()) {
            throw new IllegalArgumentException("Meme data cannot be empty");
        }
        
        if (memeRepository.existsByUrlAndCaptionAndName(meme.getUrl(), meme.getCaption(), meme.getName())) {
            throw new DuplicateMemeException("Duplicate meme not allowed");
        }

        meme.setId(System.currentTimeMillis());
        return memeRepository.save(meme);
        // if (!StringUtils.hasText(meme.getName()) ||
        //     !StringUtils.hasText(meme.getUrl()) ||
        //     !StringUtils.hasText(meme.getCaption())) {
        //     throw new IllegalArgumentException("Name, URL, and Caption cannot be empty");
        // }
        
        // boolean exists = memeRepository.existsByUrlAndCaptionAndName(
        //         meme.getUrl(), meme.getCaption(), meme.getName());
        // if (exists) {
        //     throw new DuplicateMemeException("Duplicate meme not allowed");
        // }

        // return memeRepository.save(meme);
    }

    public List<Meme> getLatest100Memes() {
        return memeRepository.findTop100ByOrderByIdDesc();
    }

    public Optional<Meme> getMemeById(Long id) {
        return memeRepository.findById(id);
    }
}
