package com.example.gamesite.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class GameController {

    // トップページ
    @GetMapping("/")
    public String index(Model m) {
        return "index";
    }

    // ゲームページ
    @GetMapping("/game")
    public String game(Model m) {
        return "game";  // templates/game.html が必要
    }
    
    @GetMapping("/gameHome")
    public String gameHome(Model m) {
        return "gameHome";  // templates/game.html が必要
    }
}
