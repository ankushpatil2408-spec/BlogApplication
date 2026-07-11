package com.BlogApplication.Controller;


import com.BlogApplication.Service.PostService;
import com.BlogApplication.model.Post;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")


public class PostController {

    @Autowired
    private PostService service;

    @GetMapping
    public List<Post>getAll(){
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Post getOne(@PathVariable Long id){
        return service.getById(id);
    }

    @PostMapping
    public Post create(@RequestBody Post post){
        return service.create(post);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.delete(id);
    }

    @PutMapping("/{id}")
    public Post update(@PathVariable Long Id,@RequestBody Post post){
        return service.update(Id,post);
    }

}
