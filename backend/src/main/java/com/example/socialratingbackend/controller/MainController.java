package com.example.socialratingbackend.controller;

import com.example.socialratingbackend.model.HistoryItem;
import com.example.socialratingbackend.model.LoginRequest;
import com.example.socialratingbackend.model.PromoCode;
import com.example.socialratingbackend.model.User;
import com.example.socialratingbackend.repository.HistoryRepository;
import com.example.socialratingbackend.repository.PromoCodeRepository;
import com.example.socialratingbackend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class MainController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PromoCodeRepository promoCodeRepository;

    @Autowired
    private HistoryRepository historyRepository;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        System.out.println("Попытка входа: " + loginRequest.getLogin());
        try {
            return userRepository.findByLogin(loginRequest.getLogin())
                    .filter(user -> user.getPasswordHash().equals(loginRequest.getPassword()))
                    .map(user -> {
                        System.out.println("Успешный вход: " + user.getLogin());
                        return ResponseEntity.ok((Object) user);
                    })
                    .orElseGet(() -> {
                        System.out.println("Неверные данные для: " + loginRequest.getLogin());
                        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Неверный логин или пароль");
                    });
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Ошибка БД: " + e.getMessage());
        }
    }

    @GetMapping("/profile/{userId}")
    public ResponseEntity<User> getProfile(@PathVariable Long userId) {
        return userRepository.findById(userId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/history/{userId}")
    public List<HistoryItem> getHistory(@PathVariable Long userId) {
        return historyRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    @GetMapping("/leaderboard")
    public List<User> getLeaderboard() {
        return userRepository.findTop10ByOrderByScoreDesc();
    }

    @PostMapping("/promo/activate")
    public ResponseEntity<?> activatePromo(@RequestBody Map<String, Object> request) {
        try {
            Long userId = Long.valueOf(request.get("userId").toString());
            String codeStr = (String) request.get("code");

            PromoCode promo = promoCodeRepository.findByCode(codeStr).orElse(null);
            if (promo == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Промокод не найден"));
            }

            if (!promo.isActive()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("message", "Промокод уже использован"));
            }

            User user = userRepository.findById(userId).orElse(null);
            if (user == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Пользователь не найден"));
            }

            // Начисляем баллы
            user.setScore(user.getScore() + promo.getPoints());
            userRepository.save(user);

            // Добавляем в историю
            HistoryItem historyItem = new HistoryItem(userId, "Активация кода: " + promo.getCode(), promo.getPoints());
            historyRepository.save(historyItem);

            // Деактивируем код
            promo.setActive(false);
            promoCodeRepository.save(promo);

            return ResponseEntity.ok(Map.of("message", "Успешно начислено " + promo.getPoints() + " баллов"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("message", "Ошибка: " + e.getMessage()));
        }
    }
}
