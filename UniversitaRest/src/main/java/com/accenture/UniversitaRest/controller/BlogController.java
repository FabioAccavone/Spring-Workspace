package com.accenture.UniversitaRest.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.accenture.UniversitaRest.dto.BlogDTO;
import com.accenture.UniversitaRest.exception.BadRequestException;
import com.accenture.UniversitaRest.model.Blog;
import com.accenture.UniversitaRest.service.BlogService;

@RestController
public class BlogController {
    
    BlogService blogService;

    public BlogController(BlogService blogService){
        this.blogService = blogService;
    }

    @GetMapping("/blogs")
    public List<Blog> getAll(){
        return blogService.getAll();
    }

    @GetMapping("/blogs/{id}")
    public Blog getById(@PathVariable Long id){
        return blogService.getById(id);
    }

    @PostMapping("/blogs")
    public Blog save(@RequestBody @Validated BlogDTO blogDTO, BindingResult bindingResult){
        if(bindingResult.hasErrors()){

            throw new BadRequestException(bindingResult.getAllErrors()
                                                        .stream()
                                                        .map(e -> e.getDefaultMessage())
                                                        .collect(Collectors.joining(", "))
                                        );
        }
        return blogService.save(blogDTO);
    }

    @PutMapping("/blogs/{id}")
    public Blog update(@PathVariable Long id,@RequestBody @Validated BlogDTO blogDTO, BindingResult bindingResult){
        if(bindingResult.hasErrors()){

            throw new BadRequestException(bindingResult.getAllErrors()
                                                        .stream()
                                                        .map(e -> e.getDefaultMessage())
                                                        .collect(Collectors.joining(", "))
                                        );
        }
        return blogService.update(id, blogDTO);
    }

    @DeleteMapping("/blogs/{id}")
    public void delete(@PathVariable Long id){
        blogService.delete(id);
    }
}
