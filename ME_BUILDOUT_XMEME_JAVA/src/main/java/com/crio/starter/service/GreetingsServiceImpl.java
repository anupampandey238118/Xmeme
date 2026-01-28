package com.crio.starter.service;

import lombok.RequiredArgsConstructor;
import com.crio.starter.exchange.ResponseDto;
import com.crio.starter.repository.GreetingsRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GreetingsServiceImpl implements GreetingsService{
    private final GreetingsRepository greetingsRepository;

    @Override
    public ResponseDto getMessage(String id) {
      return new ResponseDto(greetingsRepository.findByExtId(id).getMessage());
    }
}
