package com.crio.starter.repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;
import com.crio.starter.data.Meme;
import org.springframework.stereotype.Repository;

@Repository
public class MemeRepository {

    private final List<Meme> memes = new ArrayList<>();
    
    private final AtomicLong counter = new AtomicLong(1);

    public Meme save(Meme meme) {
        meme.setId(counter.getAndIncrement());
        memes.add(meme);
        return meme;
    }

    public List<Meme> findTop100ByOrderByIdDesc() {
        return memes.stream()
                .sorted(Comparator.comparingLong(Meme::getId).reversed())
                .limit(100)
                .collect(Collectors.toList());
    }

    public boolean existsByUrlAndCaptionAndName(String url, String caption, String name) {
        return memes.stream()
                .anyMatch(m -> m.getUrl().equals(url)
                        && m.getCaption().equals(caption)
                        && m.getName().equals(name));
    }

    public Optional<Meme> findById(Long id) {
        return memes.stream().filter(m -> m.getId().equals(id)).findFirst();
    }
    
}
