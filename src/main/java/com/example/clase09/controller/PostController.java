package com.example.clase09.controller;

import com.example.clase09.entity.Post;
import com.example.clase09.service.service.PostService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class PostController {
    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }
    @GetMapping
    public String index(Model model) {
        List<Post> posts = postService.findAll();
        model.addAttribute("posts", posts);
        return "index";
    }
    @GetMapping("/add")
    public String addPost(Model model){
        Post post = new Post();
        model.addAttribute("post", post);
        return "add";
    }
    @GetMapping("/edit/{id}")
    public String editPost(@PathVariable("id") Long id, Model model){
        model.addAttribute("post", postService.findById(id));
        return "edit";
    }

    @GetMapping("/del/{id}")
    public String delPost(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes){
        postService.deleteById(id);
        redirectAttributes.addFlashAttribute("flashMessage", "Post deleted Successfull");
        return "redirect:/";
    }
    @PostMapping("/save")
    public String savePost(@Valid Post post, BindingResult bindingResult, Model model){
        if(bindingResult.hasErrors()){
            return "add";
        }
        postService.create(post);
        return "redirect:/";
    }
    @PostMapping("update/{id}")
    public String updatePost(@PathVariable("id") int id, @Valid Post post, BindingResult result,
                             Model model) {
        if (result.hasErrors()) {
            return "edit";
        }
        postService.update(post);
        model.addAttribute("posts", postService.findAll());
        return "index";
    }
}
