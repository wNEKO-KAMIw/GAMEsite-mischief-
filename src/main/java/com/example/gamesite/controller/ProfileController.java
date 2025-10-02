package com.example.gamesite.controller;

import java.util.Random;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.gamesite.entity.User;
import com.example.gamesite.repository.UserRepository;

@Controller
public class ProfileController {

    private final UserRepository userRepository;

    public ProfileController(UserRepository ur) {
        this.userRepository = ur;
    }

    // 閲覧用ページ
    @GetMapping("/profile")
    public String profile(Model model, Authentication auth) {
        String username = auth.getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        model.addAttribute("user", user);
        model.addAttribute("fortune", getTodaysFortune());

        return "profile"; // templates/profile-view.html
    }

    // 編集用ページ
    @GetMapping("/profile/edit")
    public String editProfile(Model model, Authentication auth) {
        String username = auth.getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        model.addAttribute("user", user);
        return "profile-edit"; // templates/profile-edit.html
    }

    // プロフィール更新
    @PostMapping("/profile/edit")
    public String updateProfile(@ModelAttribute User formUser, Authentication auth) {
        String username = auth.getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setName(formUser.getName());
        user.setBirthday(formUser.getBirthday());
        user.setGender(formUser.getGender());
        user.setComment(formUser.getComment());

        userRepository.save(user);

        return "redirect:/profile?updated";
    }

    // 今日の運勢（ランダム）
    private String getTodaysFortune() {
        String[] fortunes = {"大吉", "中吉", "小吉", "吉", "凶"};
        Random r = new Random();
        return fortunes[r.nextInt(fortunes.length)];
    }
}
