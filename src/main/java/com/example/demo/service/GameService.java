package com.example.demo.service;

import com.example.demo.model.Game;
import com.example.demo.repository.GameRepository;
import com.example.demo.strategy.DiscountContext;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GameService {

    private final GameRepository gameRepository;
    private final DiscountContext discountContext;

    // Constructor Injection (ตามหลัก DIP)
    public GameService(GameRepository gameRepository, DiscountContext discountContext) {
        this.gameRepository = gameRepository;
        this.discountContext = discountContext;
    }

    public List<Game> getAllGames() {
        return gameRepository.findAll();
    }

    public Optional<Game> getGameById(Long id) {
        return gameRepository.findById(id);
    }

    public Game saveGame(Game game) {
        return gameRepository.save(game);
    }

    public void deleteGame(Long id) {
        gameRepository.deleteById(id);
    }

    // คำนวณราคาสุทธิหลังหักส่วนลดผ่าน Strategy Pattern
    public double calculateFinalPrice(Game game) {
        if (game.getPrice() == null) return 0.0;
        String type = game.getDiscountType() != null ? game.getDiscountType() : "NONE";
        return discountContext.getFinalPrice(type, game.getPrice());
    }
}