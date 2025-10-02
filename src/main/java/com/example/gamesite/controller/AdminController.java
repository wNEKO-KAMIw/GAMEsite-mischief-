package com.example.gamesite.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.gamesite.entity.Game;
import com.example.gamesite.repository.GameRepository;

@Controller
@RequestMapping("/admin/games")
public class AdminController {
    private final GameRepository repo;
    public AdminController(GameRepository repo){ this.repo = repo; }

    @GetMapping
    public String list(Model m){ m.addAttribute("games", repo.findAll()); return "admin/games/list"; }

    @GetMapping("/create")
    public String createForm(Model m){ m.addAttribute("game", new Game()); return "admin/games/form"; }

    @PostMapping("/save")
    public String save(@ModelAttribute Game game){ repo.save(game); return "redirect:/admin/games"; }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model m){ m.addAttribute("game", repo.findById(id).orElse(new Game())); return "admin/games/form"; }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id){ repo.deleteById(id); return "redirect:/admin/games"; }
}
