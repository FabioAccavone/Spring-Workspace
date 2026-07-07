package com.accenture.UniversitaRest.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.accenture.UniversitaRest.dto.BlogDTO;
import com.accenture.UniversitaRest.model.Blog;
import com.accenture.UniversitaRest.repository.BlogRepository;

@Service
public class BlogService {
    
    private BlogRepository blogRepo;
    private AutoreService autoreService;

    public BlogService(BlogRepository blogRepo, AutoreService autoreService){
        this.blogRepo = blogRepo;
        this.autoreService = autoreService;
    }

    public Blog getById(Long id){
        return blogRepo.findById(id).get();
    }

    public List<Blog> getAll(){
        return blogRepo.findAll();
    }

    public Blog save(BlogDTO blogDTO){
        Blog blog = new Blog();

        blog.setCategoria(blogDTO.getCategoria());
        blog.setContenuto(blogDTO.getContenuto());
        blog.setTempoLettura(blogDTO.getTempoLettura());
        blog.setTitolo(blogDTO.getTitolo());
        //Inizializzo l'Autore dentro BLOG
        blog.setAutore(
                autoreService.getById(blogDTO.getAutoreId())
            );

        return blogRepo.save(blog);
    }
    
    public Blog update(Long id, BlogDTO blogDTO){
        Blog blogToUpdate = blogRepo.findById(id).get();

        blogToUpdate.setCategoria(blogDTO.getCategoria());
        blogToUpdate.setContenuto(blogDTO.getContenuto());
        blogToUpdate.setTempoLettura(blogDTO.getTempoLettura());
        blogToUpdate.setTitolo(blogDTO.getTitolo());
        //Inizializzo l'Autore dentro BLOG
        blogToUpdate.setAutore(
                    autoreService.getById(blogDTO.getAutoreId())
                );

        return blogRepo.save(blogToUpdate);
    }

    public void delete(Long id){
        blogRepo.deleteById(id);
    }

}
